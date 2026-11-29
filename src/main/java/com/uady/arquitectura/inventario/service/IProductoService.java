package com.uady.arquitectura.inventario.service;

import java.util.List;

import com.uady.arquitectura.inventario.exception.OperacionInventarioException;
import com.uady.arquitectura.inventario.exception.ProductoNoEncontradoException;
import com.uady.arquitectura.inventario.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Contrato que el componente de negocio ofrece al controlador web. */
public interface IProductoService {

    /**
     * Consulta una página con un filtro opcional.
     * @param busqueda texto para buscar en nombre, código o categoría
     * @param pageable página, tamaño y orden
     * @return página de productos
     */
    Page<Producto> listarProductos(String busqueda, Pageable pageable);

    /**
     * Consulta un producto por su identificador.
     * @param id identificador del producto
     * @return producto encontrado
     * @throws ProductoNoEncontradoException si no existe el producto
     */
    Producto obtenerPorId(Long id);

    /**
     * Registra un producto nuevo.
     * @param producto datos del producto
     * @return producto persistido
     * @throws OperacionInventarioException si los datos son inválidos o el código ya existe
     */
    Producto crearProducto(Producto producto);

    /**
     * Actualiza los campos de un producto.
     * @param id identificador del producto existente
     * @param productoActualizado valores nuevos
     * @return producto actualizado
     * @throws ProductoNoEncontradoException si el producto no existe
     * @throws OperacionInventarioException si los datos son inválidos o el código está ocupado
     */
    Producto actualizarProducto(Long id, Producto productoActualizado);

    /**
     * Elimina un producto.
     * @param id identificador del producto
     * @throws ProductoNoEncontradoException si el producto no existe
     */
    void eliminarProducto(Long id);

    /**
     * Elimina en una transacción los productos existentes entre los seleccionados.
     * @param ids identificadores seleccionados
     * @return cantidad efectivamente eliminada
     * @throws OperacionInventarioException si la selección está vacía
     * @throws ProductoNoEncontradoException si ninguno de los seleccionados existe
     */
    int eliminarProductosEnLote(List<Long> ids);
}
