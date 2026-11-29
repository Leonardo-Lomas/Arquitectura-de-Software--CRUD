package com.uady.arquitectura.inventario.repository;

import java.util.Collection;

import com.uady.arquitectura.inventario.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** Interfaz de persistencia implementada por Spring Data JPA. */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Busca texto literal en nombre, código de barras y categoría.
     * @param patron patrón LIKE escapado y rodeado de comodines
     * @param pageable página, tamaño y orden
     * @return coincidencias paginadas
     */
    @Query("""
            SELECT p FROM Producto p
            WHERE LOWER(p.nombre) LIKE LOWER(:patron) ESCAPE '!'
               OR LOWER(p.codigoBarras) LIKE LOWER(:patron) ESCAPE '!'
               OR LOWER(p.categoria) LIKE LOWER(:patron) ESCAPE '!'
            """)
    Page<Producto> buscarPorTermino(@Param("patron") String patron, Pageable pageable);

    /**
     * Consulta si el código de barras está ocupado.
     * @param codigoBarras código comercial
     * @return si existe el código
     */
    boolean existsByCodigoBarras(String codigoBarras);

    /**
     * Consulta si otro producto utiliza el mismo código de barras.
     * @param codigoBarras código comercial
     * @param id producto que se está editando
     * @return si el código pertenece a otro producto
     */
    boolean existsByCodigoBarrasAndIdNot(String codigoBarras, Long id);

    /**
     * Elimina los registros existentes mediante una sola consulta.
     * @param ids identificadores solicitados
     * @return cantidad de registros eliminados
     */
    @Modifying
    @Query("DELETE FROM Producto p WHERE p.id IN :ids")
    int eliminarPorIds(@Param("ids") Collection<Long> ids);
}
