package com.uady.arquitectura.inventario.service;

import java.util.List;

import com.uady.arquitectura.inventario.exception.OperacionInventarioException;
import com.uady.arquitectura.inventario.exception.ProductoNoEncontradoException;
import com.uady.arquitectura.inventario.model.Producto;
import com.uady.arquitectura.inventario.repository.ProductoRepository;
import jakarta.validation.Validator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Aplica las reglas del inventario y establece los límites transaccionales. */
@Service
public class ProductoServiceImpl implements IProductoService {

    /** Contrato de persistencia del inventario. */
    private final ProductoRepository productoRepository;

    /** Validador de las reglas declaradas en el modelo. */
    private final Validator validator;

    /**
     * Recibe sus dependencias del contenedor Spring.
     * @param productoRepository repositorio de productos
     * @param validator validador del modelo
     */
    public ProductoServiceImpl(ProductoRepository productoRepository, Validator validator) {
        this.productoRepository = productoRepository;
        this.validator = validator;
    }

    /** {@inheritDoc} */
    @Override
    @Transactional(readOnly = true)
    public Page<Producto> listarProductos(String busqueda, Pageable pageable) {
        if (busqueda == null || busqueda.isBlank()) {
            return productoRepository.findAll(pageable);
        }
        String termino = busqueda.strip().replace("!", "!!").replace("%", "!%").replace("_", "!_");
        return productoRepository.buscarPorTermino("%" + termino + "%", pageable);
    }

    /** {@inheritDoc} */
    @Override
    @Transactional(readOnly = true)
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElseThrow(() -> productoNoEncontrado(id));
    }

    /** {@inheritDoc} */
    @Override
    @Transactional
    public Producto crearProducto(Producto producto) {
        validarProducto(producto);
        if (productoRepository.existsByCodigoBarras(producto.getCodigoBarras())) {
            throw new OperacionInventarioException("Ya existe un producto con ese código de barras.");
        }
        producto.setId(null);
        return productoRepository.save(producto);
    }

    /** {@inheritDoc} */
    @Override
    @Transactional
    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        Producto existente = obtenerPorId(id);
        validarProducto(productoActualizado);
        if (productoRepository.existsByCodigoBarrasAndIdNot(productoActualizado.getCodigoBarras(), id)) {
            throw new OperacionInventarioException("El código de barras pertenece a otro producto.");
        }
        existente.setCodigoBarras(productoActualizado.getCodigoBarras());
        existente.setNombre(productoActualizado.getNombre());
        existente.setCategoria(productoActualizado.getCategoria());
        existente.setPrecio(productoActualizado.getPrecio());
        existente.setStock(productoActualizado.getStock());
        return existente;
    }

    /** {@inheritDoc} */
    @Override
    @Transactional
    public void eliminarProducto(Long id) {
        if (productoRepository.eliminarPorIds(List.of(id)) == 0) {
            throw productoNoEncontrado(id);
        }
    }

    /** {@inheritDoc} */
    @Override
    @Transactional
    public int eliminarProductosEnLote(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new OperacionInventarioException("Selecciona al menos un producto para eliminar.");
        }
        int eliminados = productoRepository.eliminarPorIds(ids);
        if (eliminados == 0) {
            throw new ProductoNoEncontradoException("Los productos seleccionados ya no están en el inventario.");
        }
        return eliminados;
    }

    /**
     * Normaliza los campos de texto y valida el modelo.
     * @param producto producto por guardar
     */
    private void validarProducto(Producto producto) {
        if (producto.getCodigoBarras() != null) {
            producto.setCodigoBarras(producto.getCodigoBarras().strip());
        }
        if (producto.getNombre() != null) {
            producto.setNombre(producto.getNombre().strip());
        }
        if (producto.getCategoria() != null) {
            producto.setCategoria(producto.getCategoria().strip());
        }
        validator.validate(producto).stream().findFirst().ifPresent(violacion -> {
            throw new OperacionInventarioException(violacion.getMessage());
        });
    }

    /**
     * Construye el mensaje común para un identificador inexistente.
     * @param id identificador solicitado
     * @return excepción de producto faltante
     */
    private ProductoNoEncontradoException productoNoEncontrado(Long id) {
        return new ProductoNoEncontradoException("El producto con ID " + id + " ya no está en el inventario.");
    }
}
