package com.peliculas.api.Service;

import com.peliculas.api.model.Actor;
import com.peliculas.api.repository.ActorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio para la gestión de Actores
 * Contiene la lógica de negocio para operaciones CRUD
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Service
@Transactional
public class ActorService {
    
    @Autowired
    private ActorRepository actorRepository;
    
    /**
     * Obtiene todos los actores
     * @return Lista de todos los actores
     */
    public List<Actor> obtenerTodos() {
        return actorRepository.findAll();
    }
    
    /**
     * Obtiene un actor por su ID
     * @param id ID del actor
     * @return Optional con el actor si existe
     */
    public Optional<Actor> obtenerPorId(Long id) {
        return actorRepository.findById(id);
    }
    
    /**
     * Crea un nuevo actor
     * @param actor Actor a crear
     * @return Actor creado
     */
    public Actor crear(Actor actor) {
        return actorRepository.save(actor);
    }
    
    /**
     * Actualiza un actor existente
     * @param id ID del actor a actualizar
     * @param actorActualizado Datos actualizados del actor
     * @return Actor actualizado
     * @throws RuntimeException si el actor no existe
     */
    public Actor actualizar(Long id, Actor actorActualizado) {
        return actorRepository.findById(id)
            .map(actor -> {
                actor.setNombre(actorActualizado.getNombre());
                actor.setNacionalidad(actorActualizado.getNacionalidad());
                return actorRepository.save(actor);
            })
            .orElseThrow(() -> new RuntimeException("Actor no encontrado con id: " + id));
    }
    
    /**
     * Elimina un actor por su ID
     * @param id ID del actor a eliminar
     * @throws RuntimeException si el actor no existe
     */
    public void eliminar(Long id) {
        if (!actorRepository.existsById(id)) {
            throw new RuntimeException("Actor no encontrado con id: " + id);
        }
        actorRepository.deleteById(id);
    }
    
    /**
     * Busca actores por nombre
     * @param nombre Nombre o parte del nombre
     * @return Lista de actores que coinciden
     */
    public List<Actor> buscarPorNombre(String nombre) {
        return actorRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    /**
     * Busca actores por nacionalidad
     * @param nacionalidad Nacionalidad del actor
     * @return Lista de actores de esa nacionalidad
     */
    public List<Actor> buscarPorNacionalidad(String nacionalidad) {
        return actorRepository.findByNacionalidad(nacionalidad);
    }
}