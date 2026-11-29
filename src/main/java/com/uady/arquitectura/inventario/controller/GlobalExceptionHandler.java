package com.uady.arquitectura.inventario.controller;

import com.uady.arquitectura.inventario.exception.OperacionInventarioException;
import com.uady.arquitectura.inventario.exception.ProductoNoEncontradoException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Traduce excepciones del negocio y la persistencia a respuestas de la interfaz. */
@ControllerAdvice(assignableTypes = ProductoController.class)
public class GlobalExceptionHandler {

    /** Registro de incidencias técnicas del inventario. */
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /** Crea el manejador de excepciones de Spring MVC. */
    public GlobalExceptionHandler() {
    }

    /**
     * Informa una regla incumplida o la ausencia del producto solicitado.
     * @param excepcion excepción de dominio
     * @param redirect destino del mensaje flash
     * @return redirección al inventario
     */
    @ExceptionHandler({ProductoNoEncontradoException.class, OperacionInventarioException.class})
    public String manejarErrorInventario(RuntimeException excepcion, RedirectAttributes redirect) {
        redirect.addFlashAttribute("mensajeError", excepcion.getMessage());
        return "redirect:/productos";
    }

    /**
     * Informa un conflicto de integridad, incluido un código registrado concurrentemente.
     * @param excepcion error de integridad de los datos
     * @param redirect destino del mensaje flash
     * @return redirección al inventario
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public String manejarErrorIntegridad(DataIntegrityViolationException excepcion, RedirectAttributes redirect) {
        LOGGER.warn("Se rechazó un cambio por integridad del inventario.", excepcion);
        redirect.addFlashAttribute("mensajeError", "No se pudo guardar. Revisa el código de barras y los demás datos.");
        return "redirect:/productos";
    }

    /**
     * Responde con una vista independiente cuando falla el acceso a MySQL.
     * @param excepcion error de acceso a los datos
     * @return vista de servicio no disponible
     */
    @ExceptionHandler(DataAccessException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String manejarErrorBaseDatos(DataAccessException excepcion) {
        LOGGER.error("Falló el acceso a los datos del inventario.", excepcion);
        return "error/503";
    }
}
