package com.peliculas.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una Película
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Entity
@Table(name = "pelicula")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pelicula")
    private Long idPelicula;
    
    @NotBlank(message = "El título es obligatorio")
    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;
    
    @NotNull(message = "El año de estreno es obligatorio")
    @Min(value = 1888, message = "El año debe ser mayor a 1888")
    @Column(name = "anio_estreno", nullable = false)
    private Integer anioEstreno;
    
    @Column(name = "sinopsis", columnDefinition = "TEXT")
    private String sinopsis;
    
    /**
     * Relación Many-to-One con Género
     * Muchas películas pueden pertenecer a un género
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_genero", nullable = false)
    @NotNull(message = "El género es obligatorio")
    @JsonIgnoreProperties("peliculas")
    private Genero genero;
    
    /**
     * Relación Many-to-Many con Actor
     * Una película puede tener muchos actores
     * Un actor puede participar en muchas películas
     * 
     * @JoinTable define la tabla intermedia pelicula_actor
     */
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "pelicula_actor",
        joinColumns = @JoinColumn(name = "id_pelicula"),
        inverseJoinColumns = @JoinColumn(name = "id_actor")
    )
    @JsonIgnoreProperties("peliculas")
    private List<Actor> actores = new ArrayList<>();
    
    /**
     * Método auxiliar para agregar un actor a la película
     */
    public void agregarActor(Actor actor) {
        this.actores.add(actor);
        actor.getPeliculas().add(this);
    }
    
    /**
     * Método auxiliar para remover un actor de la película
     */
    public void removerActor(Actor actor) {
        this.actores.remove(actor);
        actor.getPeliculas().remove(this);
    }
}