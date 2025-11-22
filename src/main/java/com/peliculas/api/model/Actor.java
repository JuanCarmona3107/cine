package com.peliculas.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un Actor
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Entity
@Table(name = "actor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Actor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_actor")
    private Long idActor;
    
    @NotBlank(message = "El nombre del actor es obligatorio")
    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;
    
    @NotBlank(message = "La nacionalidad es obligatoria")
    @Column(name = "nacionalidad", nullable = false, length = 100)
    private String nacionalidad;
    
    /**
     * Relación Many-to-Many con Película
     * Lado inverso de la relación definida en Película
     * JsonIgnore evita ciclos infinitos en la serialización JSON
     */
    @ManyToMany(mappedBy = "actores", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Pelicula> peliculas = new ArrayList<>();
    
    /**
     * Constructor personalizado sin la lista de películas
     */
    public Actor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
}