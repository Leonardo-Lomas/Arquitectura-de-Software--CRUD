package com.uady.arquitectura.inventario.exception;

/** Señala que el producto solicitado ya no está disponible. */
public class ProductoNoEncontradoException extends RuntimeException {

    /** Identificador de la versión serializada. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con el mensaje que se mostrará en pantalla.
     * @param mensaje descripción del problema
     */
    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
