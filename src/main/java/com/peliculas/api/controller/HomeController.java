package com.peliculas.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Bienvenido a la API de Películas");
        response.put("peliculas_endpoint", "/api/peliculas");
        response.put("generos_endpoint", "/api/generos");
        return response;
    }
}
