package com.peliculas.api.controller;

import com.peliculas.api.model.Pelicula;
import com.peliculas.api.Service.PeliculaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de Películas
 * Expone endpoints para operaciones CRUD y asignación de actores
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@RestController
@RequestMapping("/api/peliculas")
@CrossOrigin(origins = "*")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    /**
     * GET /api/peliculas
     * Obtiene todas las películas
     */
    @GetMapping
    public ResponseEntity<List<Pelicula>> obtenerTodas() {
        List<Pelicula> peliculas = peliculaService.obtenerTodas();
        return ResponseEntity.ok(peliculas);
    }

    /**
     * GET /api/peliculas/{id}
     * Obtiene una película por su ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Optional<Pelicula> pelicula = peliculaService.obtenerPorId(id);
        if (pelicula.isPresent()) {
            return ResponseEntity.ok(pelicula.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Película no encontrada con id: " + id);
        }
    }

    /**
     * POST /api/peliculas
     * Crea una nueva película
     */
    @PostMapping
    public ResponseEntity<Pelicula> crear(@Valid @RequestBody Pelicula pelicula) {
        Pelicula nuevaPelicula = peliculaService.crear(pelicula);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaPelicula);
    }

    /**
     * PUT /api/peliculas/{id}
     * Actualiza una película existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Pelicula pelicula) {
        try {
            Pelicula peliculaActualizada = peliculaService.actualizar(id, pelicula);
            return ResponseEntity.ok(peliculaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * DELETE /api/peliculas/{id}
     * Elimina una película por su ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            peliculaService.eliminar(id);
            return ResponseEntity.ok("Película eliminada exitosamente");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * POST /api/peliculas/{id}/actores/{idActor}
     * Asigna un actor a una película
     */
    @PostMapping("/{id}/actores/{idActor}")
    public ResponseEntity<?> asignarActor(
            @PathVariable Long id,
            @PathVariable Long idActor) {
        try {
            Pelicula peliculaActualizada = peliculaService.asignarActor(id, idActor);
            return ResponseEntity.ok(peliculaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}/actores/{idActor}")
    public ResponseEntity<?> removerActor(
            @PathVariable Long id,
            @PathVariable Long idActor) {
        try {
            Pelicula peliculaActualizada = peliculaService.removerActor(id, idActor);
            return ResponseEntity.ok(peliculaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * GET /api/peliculas/buscar?titulo={titulo}
     * Busca películas por título
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Pelicula>> buscarPorTitulo(@RequestParam String titulo) {
        List<Pelicula> peliculas = peliculaService.buscarPorTitulo(titulo);
        return ResponseEntity.ok(peliculas);
    }

    /**
     * GET /api/peliculas/anio/{anio}
     * Busca películas por año de estreno
     */
    @GetMapping("/anio/{anio}")
    public ResponseEntity<List<Pelicula>> buscarPorAnio(@PathVariable Integer anio) {
        List<Pelicula> peliculas = peliculaService.buscarPorAnio(anio);
        return ResponseEntity.ok(peliculas);
    }

    /**
     * GET /api/peliculas/genero/{idGenero}
     * Busca películas por género
     */
    @GetMapping("/genero/{idGenero}")
    public ResponseEntity<List<Pelicula>> buscarPorGenero(@PathVariable Long idGenero) {
        List<Pelicula> peliculas = peliculaService.buscarPorGenero(idGenero);
        return ResponseEntity.ok(peliculas);
    }
}