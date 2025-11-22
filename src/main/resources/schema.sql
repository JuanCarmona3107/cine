-- ========================================
-- SCRIPT DE CREACIÓN DE BASE DE DATOS
-- Sistema de Gestión de Películas
-- ========================================

-- Crear la base de datos
DROP DATABASE IF EXISTS peliculas_db;
CREATE DATABASE peliculas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE peliculas_db;

-- ========================================
-- TABLA: genero
-- ========================================
CREATE TABLE genero (
    id_genero BIGINT AUTO_INCREMENT PRIMARY KEY,
    descripcion VARCHAR(100) NOT NULL UNIQUE,
    INDEX idx_descripcion (descripcion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ========================================
-- TABLA: pelicula
-- ========================================
CREATE TABLE pelicula (
    id_pelicula BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    anio_estreno INT NOT NULL,
    sinopsis TEXT,
    id_genero BIGINT NOT NULL,
    CONSTRAINT fk_pelicula_genero 
        FOREIGN KEY (id_genero) 
        REFERENCES genero(id_genero)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    INDEX idx_titulo (titulo),
    INDEX idx_anio (anio_estreno),
    INDEX idx_genero (id_genero)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ========================================
-- TABLA: actor
-- ========================================
CREATE TABLE actor (
    id_actor BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    nacionalidad VARCHAR(100) NOT NULL,
    INDEX idx_nombre (nombre),
    INDEX idx_nacionalidad (nacionalidad)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ========================================
-- TABLA: pelicula_actor (Relación Many-to-Many)
-- ========================================
CREATE TABLE pelicula_actor (
    id_pelicula BIGINT NOT NULL,
    id_actor BIGINT NOT NULL,
    PRIMARY KEY (id_pelicula, id_actor),
    CONSTRAINT fk_pelicula_actor_pelicula 
        FOREIGN KEY (id_pelicula) 
        REFERENCES pelicula(id_pelicula)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_pelicula_actor_actor 
        FOREIGN KEY (id_actor) 
        REFERENCES actor(id_actor)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    INDEX idx_pelicula (id_pelicula),
    INDEX idx_actor (id_actor)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ========================================
-- DATOS DE EJEMPLO
-- ========================================

-- Insertar géneros
INSERT INTO genero (descripcion) VALUES
('Acción'),
('Drama'),
('Comedia'),
('Ciencia Ficción'),
('Terror'),
('Romance'),
('Thriller'),
('Animación');

-- Insertar actores
INSERT INTO actor (nombre, nacionalidad) VALUES
('Leonardo DiCaprio', 'Estados Unidos'),
('Scarlett Johansson', 'Estados Unidos'),
('Tom Hanks', 'Estados Unidos'),
('Natalie Portman', 'Israel'),
('Robert Downey Jr.', 'Estados Unidos'),
('Penélope Cruz', 'España'),
('Javier Bardem', 'España'),
('Gael García Bernal', 'México');

-- Insertar películas
INSERT INTO pelicula (titulo, anio_estreno, sinopsis, id_genero) VALUES
('Inception', 2010, 'Un ladrón que roba secretos corporativos mediante tecnología de sueños compartidos recibe la tarea inversa de plantar una idea en la mente de un CEO.', 4),
('The Shawshank Redemption', 1994, 'Dos hombres encarcelados forjan una amistad a lo largo de varios años, encontrando consuelo y eventual redención a través de actos de decencia común.', 2),
('Forrest Gump', 1994, 'Las presidencias de Kennedy y Johnson, los eventos de Vietnam, Watergate y otras historias se desarrollan a través de la perspectiva de un hombre de Alabama con un coeficiente intelectual de 75.', 2),
('Black Widow', 2021, 'Natasha Romanoff se enfrenta a las partes más oscuras de su historial cuando surge una peligrosa conspiración con vínculos a su pasado.', 1),
('Iron Man', 2008, 'Después de ser retenido en una cueva afgana, el multimillonario ingeniero Tony Stark crea una armadura de traje única para luchar contra el mal.', 1);

-- Asignar actores a películas
INSERT INTO pelicula_actor (id_pelicula, id_actor) VALUES
(1, 1), -- Leonardo DiCaprio en Inception
(2, 1), -- Leonardo DiCaprio en The Shawshank Redemption (ejemplo ficticio)
(3, 3), -- Tom Hanks en Forrest Gump
(4, 2), -- Scarlett Johansson en Black Widow
(5, 5); -- Robert Downey Jr. en Iron Man

-- ========================================
-- CONSULTAS DE VERIFICACIÓN
-- ========================================

-- Ver todos los géneros
SELECT * FROM genero;

-- Ver todas las películas con su género
SELECT p.titulo, p.anio_estreno, g.descripcion AS genero
FROM pelicula p
INNER JOIN genero g ON p.id_genero = g.id_genero
ORDER BY p.anio_estreno DESC;

-- Ver todos los actores
SELECT * FROM actor ORDER BY nombre;

-- Ver películas con sus actores
SELECT p.titulo, a.nombre AS actor
FROM pelicula p
INNER JOIN pelicula_actor pa ON p.id_pelicula = pa.id_pelicula
INNER JOIN actor a ON pa.id_actor = a.id_actor
ORDER BY p.titulo;

-- ========================================
-- FIN DEL SCRIPT
-- ========================================