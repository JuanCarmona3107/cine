package com.peliculas.api.repository;

import com.peliculas.api.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Genero
 * Proporciona operaciones CRUD automáticas mediante JpaRepository
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Repository
public interface GeneroRepository extends JpaRepository<Genero, Long> {
    
    /**
     * Busca un género por su descripción
     * @param descripcion Descripción del género
     * @return Optional con el género si existe
     */
    Optional<Genero> findByDescripcion(String descripcion);
    
    /**
     * Verifica si existe un género con la descripción dada
     * @param descripcion Descripción del género
     * @return true si existe, false en caso contrario
     */
    boolean existsByDescripcion(String descripcion);
}