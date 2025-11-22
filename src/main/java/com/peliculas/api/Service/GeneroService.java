package com.peliculas.api.Service;

import com.peliculas.api.model.Genero;
import com.peliculas.api.repository.GeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio para la gestión de Géneros
 * Contiene la lógica de negocio para operaciones CRUD
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Service
@Transactional
public class GeneroService {
    
    @Autowired
    private GeneroRepository generoRepository;
    
    /**
     * Obtiene todos los géneros
     * @return Lista de todos los géneros
     */
    public List<Genero> obtenerTodos() {
        return generoRepository.findAll();
    }
    
    /**
     * Obtiene un género por su ID
     * @param id ID del género
     * @return Optional con el género si existe
     */
    public Optional<Genero> obtenerPorId(Long id) {
        return generoRepository.findById(id);
    }
    
    /**
     * Crea un nuevo género
     * @param genero Género a crear
     * @return Género creado
     * @throws IllegalArgumentException si ya existe un género con esa descripción
     */
    public Genero crear(Genero genero) {
        if (generoRepository.existsByDescripcion(genero.getDescripcion())) {
            throw new IllegalArgumentException(
                "Ya existe un género con la descripción: " + genero.getDescripcion()
            );
        }
        return generoRepository.save(genero);
    }
    
    /**
     * Actualiza un género existente
     * @param id ID del género a actualizar
     * @param generoActualizado Datos actualizados del género
     * @return Género actualizado
     * @throws RuntimeException si el género no existe
     */
    public Genero actualizar(Long id, Genero generoActualizado) {
        return generoRepository.findById(id)
            .map(genero -> {
                genero.setDescripcion(generoActualizado.getDescripcion());
                return generoRepository.save(genero);
            })
            .orElseThrow(() -> new RuntimeException("Género no encontrado con id: " + id));
    }
    
    /**
     * Elimina un género por su ID
     * @param id ID del género a eliminar
     * @throws RuntimeException si el género no existe
     */
    public void eliminar(Long id) {
        if (!generoRepository.existsById(id)) {
            throw new RuntimeException("Género no encontrado con id: " + id);
        }
        generoRepository.deleteById(id);
    }
    
    /**
     * Busca un género por su descripción
     * @param descripcion Descripción del género
     * @return Optional con el género si existe
     */
    public Optional<Genero> buscarPorDescripcion(String descripcion) {
        return generoRepository.findByDescripcion(descripcion);
    }
}