package com.peliculas.api.controller;

import com.peliculas.api.model.Genero;
import com.peliculas.api.Service.GeneroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de Géneros
 * Expone endpoints para operaciones CRUD
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@RestController
@RequestMapping("/api/generos")
@CrossOrigin(origins = "*")
public class GeneroController {

    @Autowired
    private GeneroService generoService;

    /**
     * GET /api/generos
     * Obtiene todos los géneros
     */
    @GetMapping
    public ResponseEntity<List<Genero>> obtenerTodos() {
        List<Genero> generos = generoService.obtenerTodos();
        return ResponseEntity.ok(generos);
    }

    /**
     * GET /api/generos/{id}
     * Obtiene un género por su ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Optional<Genero> genero = generoService.obtenerPorId(id);
        if (genero.isPresent()) {
            return ResponseEntity.ok(genero.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Género no encontrado con id: " + id);
        }
    }

    /**
     * POST /api/generos
     * Crea un nuevo género
     */
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Genero genero) {
        try {
            Genero nuevoGenero = generoService.crear(genero);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoGenero);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * PUT /api/generos/{id}
     * Actualiza un género existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Genero genero) {
        try {
            Genero generoActualizado = generoService.actualizar(id, genero);
            return ResponseEntity.ok(generoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * DELETE /api/generos/{id}
     * Elimina un género por su ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            generoService.eliminar(id);
            return ResponseEntity.ok("Género eliminado exitosamente");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}