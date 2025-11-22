package com.peliculas.api.controller;

import com.peliculas.api.model.Actor;
import com.peliculas.api.Service.ActorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de Actores
 * Expone endpoints para operaciones CRUD
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@RestController
@RequestMapping("/api/actores")
@CrossOrigin(origins = "*")
public class ActorController {

    @Autowired
    private ActorService actorService;

    /**
     * GET /api/actores
     * Obtiene todos los actores
     */
    @GetMapping
    public ResponseEntity<List<Actor>> obtenerTodos() {
        List<Actor> actores = actorService.obtenerTodos();
        return ResponseEntity.ok(actores);
    }

    /**
     * GET /api/actores/{id}
     * Obtiene un actor por su ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Optional<Actor> actor = actorService.obtenerPorId(id);
        if (actor.isPresent()) {
            return ResponseEntity.ok(actor.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Actor no encontrado con id: " + id);
        }
    }

    /**
     * POST /api/actores
     * Crea un nuevo actor
     */
    @PostMapping
    public ResponseEntity<Actor> crear(@Valid @RequestBody Actor actor) {
        Actor nuevoActor = actorService.crear(actor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoActor);
    }

    /**
     * PUT /api/actores/{id}
     * Actualiza un actor existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Actor actor) {
        try {
            Actor actorActualizado = actorService.actualizar(id, actor);
            return ResponseEntity.ok(actorActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * DELETE /api/actores/{id}
     * Elimina un actor por su ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            actorService.eliminar(id);
            return ResponseEntity.ok("Actor eliminado exitosamente");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * GET /api/actores/buscar?nombre={nombre}
     * Busca actores por nombre
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Actor>> buscarPorNombre(@RequestParam String nombre) {
        List<Actor> actores = actorService.buscarPorNombre(nombre);
        return ResponseEntity.ok(actores);
    }
}