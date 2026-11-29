package com.uady.arquitectura.inventario.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Producto persistido en la tabla de inventario {@code productos}. */
@Entity
@Table(name = "productos", uniqueConstraints =
        @UniqueConstraint(name = "uk_productos_codigo_barras", columnNames = "codigo_barras"))
public class Producto {

    /** Identificador generado por MySQL. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Código comercial único que conserva ceros iniciales. */
    @NotBlank(message = "Escribe el código de barras.")
    @Size(max = 30, message = "Usa como máximo 30 caracteres en el código.")
    @Column(name = "codigo_barras", nullable = false, length = 30)
    private String codigoBarras;

    /** Nombre comercial del producto. */
    @NotBlank(message = "Escribe el nombre del producto.")
    @Size(max = 120, message = "Usa como máximo 120 caracteres en el nombre.")
    @Column(nullable = false, length = 120)
    private String nombre;

    /** Categoría comercial del producto. */
    @NotBlank(message = "Escribe la categoría.")
    @Size(max = 60, message = "Usa como máximo 60 caracteres en la categoría.")
    @Column(nullable = false, length = 60)
    private String categoria;

    /** Precio unitario en pesos mexicanos. */
    @NotNull(message = "Escribe el precio.")
    @DecimalMin(value = "0.01", message = "El precio mínimo es $0.01.")
    @Digits(integer = 8, fraction = 2, message = "Usa hasta ocho enteros y dos decimales en el precio.")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    /** Cantidad de unidades disponibles. */
    @NotNull(message = "Escribe la cantidad de existencias.")
    @Min(value = 0, message = "Las existencias deben ser cero o más.")
    @Column(nullable = false)
    private Integer stock;

    /** Crea un producto vacío para JPA y para el enlace de formularios. */
    public Producto() {
    }

    /**
     * Obtiene el valor del atributo.
     * @return identificador generado por MySQL
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el valor del atributo.
     * @param id identificador generado por MySQL
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el valor del atributo.
     * @return código comercial único que conserva ceros iniciales
     */
    public String getCodigoBarras() {
        return codigoBarras;
    }

    /**
     * Asigna el valor del atributo.
     * @param codigoBarras código comercial único que conserva ceros iniciales
     */
    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    /**
     * Obtiene el valor del atributo.
     * @return nombre comercial del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el valor del atributo.
     * @param nombre nombre comercial del producto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el valor del atributo.
     * @return categoría comercial del producto
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Asigna el valor del atributo.
     * @param categoria categoría comercial del producto
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Obtiene el valor del atributo.
     * @return precio unitario en pesos mexicanos
     */
    public BigDecimal getPrecio() {
        return precio;
    }

    /**
     * Asigna el valor del atributo.
     * @param precio precio unitario en pesos mexicanos
     */
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    /**
     * Obtiene el valor del atributo.
     * @return cantidad de unidades disponibles
     */
    public Integer getStock() {
        return stock;
    }

    /**
     * Asigna el valor del atributo.
     * @param stock cantidad de unidades disponibles
     */
    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
