package com.peliculas.api.repository;

import com.peliculas.api.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Actor
 * Proporciona operaciones CRUD automáticas mediante JpaRepository
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
    
    /**
     * Busca actores por nombre (búsqueda parcial, case-insensitive)
     * @param nombre Nombre o parte del nombre
     * @return Lista de actores que coinciden
     */
    List<Actor> findByNombreContainingIgnoreCase(String nombre);
    
    /**
     * Busca actores por nacionalidad
     * @param nacionalidad Nacionalidad del actor
     * @return Lista de actores de esa nacionalidad
     */
    List<Actor> findByNacionalidad(String nacionalidad);
    
    /**
     * Verifica si existe un actor con el nombre dado
     * @param nombre Nombre del actor
     * @return true si existe, false en caso contrario
     */
    boolean existsByNombre(String nombre);
}