package com.uady.arquitectura.inventario.exception;

/** Señala el incumplimiento de una regla de inventario. */
public class OperacionInventarioException extends RuntimeException {

    /** Identificador de la versión serializada. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con el mensaje que se mostrará en pantalla.
     * @param mensaje descripción del problema
     */
    public OperacionInventarioException(String mensaje) {
        super(mensaje);
    }
}
