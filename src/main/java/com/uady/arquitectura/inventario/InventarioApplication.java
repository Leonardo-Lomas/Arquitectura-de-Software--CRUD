package com.uady.arquitectura.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Punto de entrada y raíz del escaneo de componentes Spring. */
@SpringBootApplication
public class InventarioApplication {

    /** Crea la clase de configuración principal de Spring Boot. */
    public InventarioApplication() {
    }

    /**
     * Inicia el contexto de Spring y el servidor HTTP.
     * @param args argumentos de inicio
     */
    public static void main(String[] args) {
        SpringApplication.run(InventarioApplication.class, args);
    }
}
