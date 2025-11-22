package com.peliculas.api.repository;

import com.peliculas.api.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Pelicula
 * Proporciona operaciones CRUD automáticas mediante JpaRepository
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    
    /**
     * Busca películas por título (búsqueda parcial, case-insensitive)
     * @param titulo Título o parte del título
     * @return Lista de películas que coinciden
     */
    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
    
    /**
     * Busca películas por año de estreno
     * @param anio Año de estreno
     * @return Lista de películas del año especificado
     */
    List<Pelicula> findByAnioEstreno(Integer anio);
    
    /**
     * Busca películas por género
     * @param idGenero ID del género
     * @return Lista de películas del género especificado
     */
    @Query("SELECT p FROM Pelicula p WHERE p.genero.idGenero = :idGenero")
    List<Pelicula> findByGenero(@Param("idGenero") Long idGenero);
    
    /**
     * Busca películas en las que participa un actor específico
     * @param idActor ID del actor
     * @return Lista de películas con ese actor
     */
    @Query("SELECT p FROM Pelicula p JOIN p.actores a WHERE a.idActor = :idActor")
    List<Pelicula> findByActor(@Param("idActor") Long idActor);
}