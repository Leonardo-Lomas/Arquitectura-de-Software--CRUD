package com.uady.arquitectura.inventario.controller;

import java.util.List;

import com.uady.arquitectura.inventario.model.Producto;
import com.uady.arquitectura.inventario.service.IProductoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Publica las rutas HTTP del CRUD y prepara el modelo de Thymeleaf. */
@Controller
public class ProductoController {

    /** Tamaño predeterminado de la página. */
    private static final int TAMANO_PAGINA = 5;

    /** Tamaño máximo aceptado por página. */
    private static final int TAMANO_MAXIMO = 50;

    /** Contrato de negocio del inventario. */
    private final IProductoService productoService;

    /**
     * Recibe el servicio de productos del contenedor Spring.
     * @param productoService contrato del inventario
     */
    public ProductoController(IProductoService productoService) {
        this.productoService = productoService;
    }

    /**
     * Limita el enlace del formulario a los campos editables.
     * @param binder enlazador de datos de Spring MVC
     */
    @InitBinder("formulario")
    public void configurarFormulario(WebDataBinder binder) {
        binder.setAllowedFields("codigoBarras", "nombre", "categoria", "precio", "stock");
    }

    /**
     * Lista el inventario, con filtro opcional y orden ascendente por identificador.
     * @param page número de página a partir de cero
     * @param size cantidad de registros por página
     * @param busqueda filtro opcional
     * @param model atributos que recibe Thymeleaf
     * @return vista principal
     */
    @GetMapping({"/", "/productos"})
    public String listarInventario(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "") String busqueda, Model model) {
        int tamano = size > 0 && size <= TAMANO_MAXIMO ? size : TAMANO_PAGINA;
        Sort orden = Sort.by("id");
        Page<Producto> productos = productoService.listarProductos(
                busqueda, PageRequest.of(Math.max(0, page), tamano, orden));
        int ultimaPagina = Math.max(0, productos.getTotalPages() - 1);
        if (productos.getNumber() > ultimaPagina) {
            productos = productoService.listarProductos(busqueda, PageRequest.of(ultimaPagina, tamano, orden));
        }
        model.addAttribute("paginaProductos", productos);
        model.addAttribute("busqueda", busqueda);
        if (!model.containsAttribute("formulario")) {
            model.addAttribute("formulario", new Producto());
        }
        return "index";
    }

    /**
     * Procesa el alta de un producto.
     * @param formulario campos enviados
     * @param resultado errores de enlace y validación
     * @param redirect atributos para conservar retroalimentación
     * @return redirección al inventario
     */
    @PostMapping("/productos/crear")
    public String crearProducto(@Valid @ModelAttribute("formulario") Producto formulario,
            BindingResult resultado, RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            conservarFormulario(formulario, resultado, null, redirect);
        } else {
            Producto guardado = productoService.crearProducto(formulario);
            redirect.addFlashAttribute("mensajeExito", "Producto registrado: " + guardado.getNombre());
        }
        return "redirect:/productos";
    }

    /**
     * Procesa la edición de un producto existente.
     * @param id identificador de la ruta
     * @param formulario campos nuevos
     * @param resultado errores de enlace y validación
     * @param redirect atributos para conservar retroalimentación
     * @return redirección al inventario
     */
    @PostMapping("/productos/actualizar/{id}")
    public String actualizarProducto(@PathVariable Long id,
            @Valid @ModelAttribute("formulario") Producto formulario,
            BindingResult resultado, RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            conservarFormulario(formulario, resultado, id, redirect);
        } else {
            Producto actualizado = productoService.actualizarProducto(id, formulario);
            redirect.addFlashAttribute("mensajeExito", "Producto actualizado: " + actualizado.getNombre());
        }
        return "redirect:/productos";
    }

    /**
     * Procesa la eliminación por fila.
     * @param id identificador de la ruta
     * @param redirect atributos para conservar retroalimentación
     * @return redirección al inventario
     */
    @PostMapping("/productos/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id, RedirectAttributes redirect) {
        productoService.eliminarProducto(id);
        redirect.addFlashAttribute("mensajeExito", "Producto eliminado del inventario.");
        return "redirect:/productos";
    }

    /**
     * Procesa la eliminación de los productos seleccionados en la página.
     * @param ids identificadores de las casillas marcadas
     * @param redirect atributos para conservar retroalimentación
     * @return redirección al inventario
     */
    @PostMapping("/productos/eliminar-lote")
    public String eliminarSeleccionados(@RequestParam(name = "ids", required = false) List<Long> ids,
            RedirectAttributes redirect) {
        int cantidad = productoService.eliminarProductosEnLote(ids);
        String mensaje = cantidad == 1 ? "Se eliminó un producto." : "Se eliminaron " + cantidad + " productos.";
        redirect.addFlashAttribute("mensajeExito", mensaje);
        return "redirect:/productos";
    }

    /**
     * Conserva los valores y errores del formulario hasta el siguiente listado.
     * @param formulario datos enviados
     * @param resultado errores de validación
     * @param id identificador de edición, o nulo para alta
     * @param redirect destino de los atributos flash
     */
    private void conservarFormulario(Producto formulario, BindingResult resultado, Long id,
            RedirectAttributes redirect) {
        redirect.addFlashAttribute("formulario", formulario);
        redirect.addFlashAttribute(BindingResult.MODEL_KEY_PREFIX + "formulario", resultado);
        redirect.addFlashAttribute("abrirFormulario", true);
        redirect.addFlashAttribute("edicionId", id);
    }
}
