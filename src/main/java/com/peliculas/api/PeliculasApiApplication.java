package com.peliculas.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot
 * Sistema de Gestión de Películas API REST
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@SpringBootApplication
public class PeliculasApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PeliculasApiApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("🎬 API de Películas iniciada correctamente");
        System.out.println("📍 Servidor: http://localhost:8080");
        System.out.println("📚 Endpoints disponibles:");
        System.out.println("   - GET    /api/peliculas");
        System.out.println("   - GET    /api/generos");
        System.out.println("   - GET    /api/actores");
        System.out.println("==============================================\n");
    }
}