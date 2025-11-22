package com.peliculas.api.Service;

import com.peliculas.api.model.Actor;
import com.peliculas.api.model.Pelicula;
import com.peliculas.api.repository.ActorRepository;
import com.peliculas.api.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio para la gestión de Películas
 * Contiene la lógica de negocio para operaciones CRUD y asignación de actores
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Service
@Transactional
public class PeliculaService {
    
    @Autowired
    private PeliculaRepository peliculaRepository;
    
    @Autowired
    private ActorRepository actorRepository;
    
    /**
     * Obtiene todas las películas
     * @return Lista de todas las películas
     */
    public List<Pelicula> obtenerTodas() {
        return peliculaRepository.findAll();
    }
    
    /**
     * Obtiene una película por su ID
     * @param id ID de la película
     * @return Optional con la película si existe
     */
    public Optional<Pelicula> obtenerPorId(Long id) {
        return peliculaRepository.findById(id);
    }
    
    /**
     * Crea una nueva película
     * @param pelicula Película a crear
     * @return Película creada
     */
    public Pelicula crear(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }
    
    /**
     * Actualiza una película existente
     * @param id ID de la película a actualizar
     * @param peliculaActualizada Datos actualizados de la película
     * @return Película actualizada
     * @throws RuntimeException si la película no existe
     */
    public Pelicula actualizar(Long id, Pelicula peliculaActualizada) {
        return peliculaRepository.findById(id)
            .map(pelicula -> {
                pelicula.setTitulo(peliculaActualizada.getTitulo());
                pelicula.setAnioEstreno(peliculaActualizada.getAnioEstreno());
                pelicula.setSinopsis(peliculaActualizada.getSinopsis());
                pelicula.setGenero(peliculaActualizada.getGenero());
                return peliculaRepository.save(pelicula);
            })
            .orElseThrow(() -> new RuntimeException("Película no encontrada con id: " + id));
    }
    
    /**
     * Elimina una película por su ID
     * @param id ID de la película a eliminar
     * @throws RuntimeException si la película no existe
     */
    public void eliminar(Long id) {
        if (!peliculaRepository.existsById(id)) {
            throw new RuntimeException("Película no encontrada con id: " + id);
        }
        peliculaRepository.deleteById(id);
    }
    
    /**
     * Asigna un actor a una película
     * @param idPelicula ID de la película
     * @param idActor ID del actor
     * @return Película actualizada con el actor asignado
     * @throws RuntimeException si la película o el actor no existen
     */
    public Pelicula asignarActor(Long idPelicula, Long idActor) {
        Pelicula pelicula = peliculaRepository.findById(idPelicula)
            .orElseThrow(() -> new RuntimeException("Película no encontrada con id: " + idPelicula));
        
        Actor actor = actorRepository.findById(idActor)
            .orElseThrow(() -> new RuntimeException("Actor no encontrado con id: " + idActor));
        
        // Verificar si el actor ya está asignado a la película
        if (pelicula.getActores().contains(actor)) {
            throw new IllegalArgumentException(
                "El actor ya está asignado a esta película"
            );
        }
        
        pelicula.agregarActor(actor);
        return peliculaRepository.save(pelicula);
    }
    
    /**
     * Remueve un actor de una película
     * @param idPelicula ID de la película
     * @param idActor ID del actor
     * @return Película actualizada sin el actor
     * @throws RuntimeException si la película o el actor no existen
     */
    public Pelicula removerActor(Long idPelicula, Long idActor) {
        Pelicula pelicula = peliculaRepository.findById(idPelicula)
            .orElseThrow(() -> new RuntimeException("Película no encontrada con id: " + idPelicula));
        
        Actor actor = actorRepository.findById(idActor)
            .orElseThrow(() -> new RuntimeException("Actor no encontrado con id: " + idActor));
        
        pelicula.removerActor(actor);
        return peliculaRepository.save(pelicula);
    }
    
    /**
     * Busca películas por título
     * @param titulo Título o parte del título
     * @return Lista de películas que coinciden
     */
    public List<Pelicula> buscarPorTitulo(String titulo) {
        return peliculaRepository.findByTituloContainingIgnoreCase(titulo);
    }
    
    /**
     * Busca películas por año de estreno
     * @param anio Año de estreno
     * @return Lista de películas del año especificado
     */
    public List<Pelicula> buscarPorAnio(Integer anio) {
        return peliculaRepository.findByAnioEstreno(anio);
    }
    
    /**
     * Busca películas por género
     * @param idGenero ID del género
     * @return Lista de películas del género especificado
     */
    public List<Pelicula> buscarPorGenero(Long idGenero) {
        return peliculaRepository.findByGenero(idGenero);
    }
}