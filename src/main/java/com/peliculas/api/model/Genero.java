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
 * Entidad que representa un Género cinematográfico
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Entity
@Table(name = "genero")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Genero {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_genero")
    private Long idGenero;
    
    @NotBlank(message = "La descripción del género es obligatoria")
    @Column(name = "descripcion", nullable = false, length = 100)
    private String descripcion;
    
    /**
     * Relación One-to-Many con Película
     * Un género puede tener muchas películas
     * JsonIgnore evita ciclos infinitos en la serialización JSON
     */
    @OneToMany(mappedBy = "genero", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Pelicula> peliculas = new ArrayList<>();
    
    /**
     * Constructor personalizado sin la lista de películas
     */
    public Genero(String descripcion) {
        this.descripcion = descripcion;
    }
}