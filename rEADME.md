# 🎬 Sistema de Gestión de Películas - API REST

![Java](https://img.shields.io/badge/Java-17-orange?style=flat&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?style=flat&logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.8+-red?style=flat&logo=apache-maven)

## 📋 Descripción

API REST desarrollada con **Spring Boot** para la gestión de películas, géneros y actores. Implementa operaciones CRUD completas y relaciones many-to-many entre entidades utilizando JPA/Hibernate y MySQL como base de datos.

Este proyecto fue desarrollado como actividad académica siguiendo las mejores prácticas de desarrollo con Spring Boot.

---

## 🚀 Tecnologías Utilizadas

| Tecnología | Versión | Descripción |
|-----------|---------|-------------|
| **Java** | 17 | Lenguaje de programación |
| **Spring Boot** | 3.2.0 | Framework para aplicaciones Java |
| **Spring Data JPA** | 3.2.0 | Persistencia de datos |
| **Hibernate** | 6.x | ORM (Object-Relational Mapping) |
| **MySQL** | 8.0+ | Base de datos relacional |
| **Maven** | 3.8+ | Gestor de dependencias |
| **Lombok** | Latest | Reducción de código boilerplate |
| **Bean Validation** | 3.0 | Validación de datos |

---

## 📁 Estructura del Proyecto

```
peliculas-api/
├── src/
│   ├── main/
│   │   ├── java/com/peliculas/api/
│   │   │   ├── PeliculasApiApplication.java  # Clase principal
│   │   │   ├── model/                         # Entidades JPA
│   │   │   │   ├── Pelicula.java
│   │   │   │   ├── Genero.java
│   │   │   │   └── Actor.java
│   │   │   ├── repository/                    # Repositorios
│   │   │   │   ├── PeliculaRepository.java
│   │   │   │   ├── GeneroRepository.java
│   │   │   │   └── ActorRepository.java
│   │   │   ├── service/                       # Lógica de negocio
│   │   │   │   ├── PeliculaService.java
│   │   │   │   ├── GeneroService.java
│   │   │   │   └── ActorService.java
│   │   │   └── controller/                    # Controladores REST
│   │   │       ├── PeliculaController.java
│   │   │       ├── GeneroController.java
│   │   │       └── ActorController.java
│   │   └── resources/
│   │       ├── application.properties         # Configuración
│   │       └── schema.sql                     # Script SQL
│   └── test/                                  # Pruebas unitarias
├── pom.xml                                    # Dependencias Maven
└── README.md                                  # Documentación
```

---

## 📦 Instalación y Configuración

### 1️⃣ Requisitos Previos

Asegúrate de tener instalado:

- ☕ **Java 17 o superior**
  ```bash
  java -version
  ```

- 🔧 **Maven 3.9.11+**
  ```bash
  mvn -version
  ```

- 🐬 **MySQL 9.5+**
  ```bash
  mysql --version
  ```

- 📮 **Postman** (opcional, para probar la API)

---

### 2️⃣ Clonar o Descargar el Proyecto

Si tienes el proyecto en Git:
```bash
git clone <url-del-repositorio>
cd peliculas-api
```

O simplemente descomprime el archivo ZIP en tu carpeta de proyectos.

---

### 3️⃣ Configurar la Base de Datos MySQL

#### Paso 1: Iniciar sesión en MySQL
```bash
mysql -u root -p
```

#### Paso 2: Ejecutar el script SQL
```sql
source /ruta/completa/al/archivo/schema.sql
```

O copia y pega el contenido del archivo `schema.sql` directamente en la consola MySQL.

#### Paso 3: Verificar la creación
```sql
USE peliculas_db;
SHOW TABLES;
```

Deberías ver 4 tablas:
- `genero`
- `pelicula`
- `actor`
- `pelicula_actor`

---

### 4️⃣ Configurar application.properties

Abre el archivo `src/main/resources/application.properties` y actualiza las credenciales de MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/peliculas_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD_AQUI
```

**⚠️ IMPORTANTE:** Reemplaza `TU_PASSWORD_AQUI` con tu contraseña real de MySQL.

---

### 5️⃣ Instalar Dependencias

Desde la raíz del proyecto, ejecuta:

```bash
mvn clean install
```

Este comando:
- Descarga todas las dependencias del `pom.xml`
- Compila el proyecto
- Ejecuta las pruebas (si existen)

---

### 6️⃣ Ejecutar la Aplicación

Existen varias formas de ejecutar el proyecto:

#### Opción 1: Con Maven
```bash
mvn spring-boot:run
```

#### Opción 2: Con Java directamente
```bash
mvn clean package
java -jar target/peliculas-api-1.0.0.jar
```

#### Opción 3: Desde tu IDE
- Abre el proyecto en **IntelliJ IDEA** o **Eclipse**
- Ejecuta la clase `PeliculasApiApplication.java`

---

### 7️⃣ Verificar que la API está funcionando

Una vez iniciada la aplicación, deberías ver en la consola:

```
🎬 API de Películas iniciada correctamente
📍 Servidor: http://localhost:8080
```

Prueba accediendo a:
```
http://localhost:8080/api/peliculas
```

---

## 📡 Endpoints de la API

### 🎬 **PELÍCULAS**

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/peliculas` | Obtener todas las películas |
| `GET` | `/api/peliculas/{id}` | Obtener película por ID |
| `POST` | `/api/peliculas` | Crear nueva película |
| `PUT` | `/api/peliculas/{id}` | Actualizar película |
| `DELETE` | `/api/peliculas/{id}` | Eliminar película |
| `POST` | `/api/peliculas/{id}/actores/{idActor}` | Asignar actor a película |
| `DELETE` | `/api/peliculas/{id}/actores/{idActor}` | Remover actor de película |
| `GET` | `/api/peliculas/buscar?titulo={titulo}` | Buscar por título |
| `GET` | `/api/peliculas/anio/{anio}` | Buscar por año |
| `GET` | `/api/peliculas/genero/{idGenero}` | Buscar por género |

### 🎭 **GÉNEROS**

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/generos` | Obtener todos los géneros |
| `GET` | `/api/generos/{id}` | Obtener género por ID |
| `POST` | `/api/generos` | Crear nuevo género |
| `PUT` | `/api/generos/{id}` | Actualizar género |
| `DELETE` | `/api/generos/{id}` | Eliminar género |

### 🎭 **ACTORES**

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/actores` | Obtener todos los actores |
| `GET` | `/api/actores/{id}` | Obtener actor por ID |
| `POST` | `/api/actores` | Crear nuevo actor |
| `PUT` | `/api/actores/{id}` | Actualizar actor |
| `DELETE` | `/api/actores/{id}` | Eliminar actor |
| `GET` | `/api/actores/buscar?nombre={nombre}` | Buscar por nombre |

---

## 📮 Ejemplos de Peticiones con Postman

### 1️⃣ Crear un Género

**POST** `http://localhost:8080/api/generos`

**Body (JSON):**
```json
{
  "descripcion": "Aventura"
}
```

**Respuesta:**
```json
{
  "idGenero": 9,
  "descripcion": "Aventura"
}
```

---

### 2️⃣ Crear un Actor

**POST** `http://localhost:8080/api/actores`

**Body (JSON):**
```json
{
  "nombre": "Brad Pitt",
  "nacionalidad": "Estados Unidos"
}
```

**Respuesta:**
```json
{
  "idActor": 9,
  "nombre": "Brad Pitt",
  "nacionalidad": "Estados Unidos"
}
```

---

### 3️⃣ Crear una Película

**POST** `http://localhost:8080/api/peliculas`

**Body (JSON):**
```json
{
  "titulo": "The Matrix",
  "anioEstreno": 1999,
  "sinopsis": "Un hacker descubre la verdad sobre su realidad y su papel en la guerra contra sus controladores.",
  "genero": {
    "idGenero": 4
  }
}
```

**Respuesta:**
```json
{
  "idPelicula": 6,
  "titulo": "The Matrix",
  "anioEstreno": 1999,
  "sinopsis": "Un hacker descubre la verdad sobre su realidad y su papel en la guerra contra sus controladores.",
  "genero": {
    "idGenero": 4,
    "descripcion": "Ciencia Ficción"
  },
  "actores": []
}
```

---

### 4️⃣ Asignar Actor a Película

**POST** `http://localhost:8080/api/peliculas/6/actores/1`

**Respuesta:**
```json
{
  "idPelicula": 6,
  "titulo": "The Matrix",
  "anioEstreno": 1999,
  "sinopsis": "Un hacker descubre la verdad sobre su realidad...",
  "genero": {
    "idGenero": 4,
    "descripcion": "Ciencia Ficción"
  },
  "actores": [
    {
      "idActor": 1,
      "nombre": "Leonardo DiCaprio",
      "nacionalidad": "Estados Unidos"
    }
  ]
}
```

---

### 5️⃣ Obtener todas las Películas

**GET** `http://localhost:8080/api/peliculas`

**Respuesta:**
```json
[
  {
    "idPelicula": 1,
    "titulo": "Inception",
    "anioEstreno": 2010,
    "sinopsis": "Un ladrón que roba secretos corporativos...",
    "genero": {
      "idGenero": 4,
      "descripcion": "Ciencia Ficción"
    },
    "actores": [
      {
        "idActor": 1,
        "nombre": "Leonardo DiCaprio",
        "nacionalidad": "Estados Unidos"
      }
    ]
  },
  ...
]
```

---

### 6️⃣ Actualizar una Película

**PUT** `http://localhost:8080/api/peliculas/1`

**Body (JSON):**
```json
{
  "titulo": "Inception - Edición Especial",
  "anioEstreno": 2010,
  "sinopsis": "NUEVA SINOPSIS: Un ladrón que roba secretos...",
  "genero": {
    "idGenero": 4
  }
}
```

---

### 7️⃣ Eliminar una Película

**DELETE** `http://localhost:8080/api/peliculas/6`

**Respuesta:**
```
"Película eliminada exitosamente"
```

---

## 🔍 Búsquedas Personalizadas

### Buscar Película por Título
```
GET http://localhost:8080/api/peliculas/buscar?titulo=Matrix
```

### Buscar Películas por Año
```
GET http://localhost:8080/api/peliculas/anio/2010
```

### Buscar Películas por Género
```
GET http://localhost:8080/api/peliculas/genero/4
```

### Buscar Actor por Nombre
```
GET http://localhost:8080/api/actores/buscar?nombre=Leonardo
```

---

## 🏗️ Modelo de Datos

### Diagrama de Relaciones

```
┌─────────────┐         ┌──────────────┐         ┌─────────────┐
│   GENERO    │         │   PELICULA   │         │    ACTOR    │
├─────────────┤         ├──────────────┤         ├─────────────┤
│ id_genero   │◄───────┤│ id_pelicula  │         │ id_actor    │
│ descripcion │        1│ titulo       │         │ nombre      │
└─────────────┘         │ anio_estreno │         │ nacionalidad│
                        │ sinopsis     │         └─────────────┘
                        │ id_genero FK │                 ▲
                        └──────────────┘                 │
                               │                         │
                               │            ┌────────────┴────────────┐
                               │            │   PELICULA_ACTOR       │
                               └───────────►│  (Many-to-Many)        │
                                          N │ id_pelicula FK         │
                                            │ id_actor FK            │
                                            └────────────────────────┘
```

### Relaciones
- **Género → Película**: One-to-Many (Un género tiene muchas películas)
- **Película ↔ Actor**: Many-to-Many (Una película tiene muchos actores, un actor participa en muchas películas)

---

## ⚙️ Configuración Avanzada

### Cambiar el Puerto del Servidor

En `application.properties`:
```properties
server.port=9090
```

### Habilitar/Deshabilitar SQL en Consola

```properties
# Mostrar SQL
spring.jpa.show-sql=true

# No mostrar SQL
spring.jpa.show-sql=false
```

### Estrategias de DDL

```properties
# Actualizar esquema (recomendado para desarrollo)
spring.jpa.hibernate.ddl-auto=update

# Crear desde cero (elimina datos)
spring.jpa.hibernate.ddl-auto=create

# Solo validar
spring.jpa.hibernate.ddl-auto=validate

# No hacer nada
spring.jpa.hibernate.ddl-auto=none
```

---

## 🐛 Solución de Problemas

### Error: "Access denied for user 'root'@'localhost'"
**Solución:** Verifica tu usuario y contraseña en `application.properties`

### Error: "Unknown database 'peliculas_db'"
**Solución:** Ejecuta el script `schema.sql` en MySQL

### Error: "Port 8080 is already in use"
**Solución:** Cambia el puerto en `application.properties` o detén el proceso que usa el puerto 8080

### Error: "Cannot resolve symbol 'Lombok'"
**Solución:** Instala el plugin de Lombok en tu IDE:
- **IntelliJ IDEA**: Settings → Plugins → Buscar "Lombok" → Install
- **Eclipse**: Descarga `lombok.jar` desde projectlombok.org y ejecútalo

---

## 📚 Recursos Adicionales

- [Documentación Spring Boot](https://spring.io/projects/spring-boot)
- [Documentación Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Hibernate Documentation](https://hibernate.org/orm/documentation/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Postman Learning Center](https://learning.postman.com/)

---

## 👨‍💻 Autor

**Tu Nombre**  
Proyecto Académico - Sistema de Gestión de Películas  
Curso: Desarrollo de APIs REST con Spring Boot

---

## 📄 Licencia

Este proyecto es de código abierto y está disponible para fines educativos.

---

## ✅ Checklist de Entrega

- [x] Estructura de packages correcta
- [x] Entidades JPA con relaciones (@ManyToOne, @ManyToMany)
- [x] Repositorios que extienden JpaRepository
- [x] Servicios con lógica de negocio CRUD
- [x] Controladores REST con todos los endpoints
- [x] Script SQL con tablas y datos de ejemplo
- [x] README completo con instrucciones
- [x] Código limpio y comentado
- [x] Validaciones con Bean Validation
- [x] Manejo de errores con ResponseEntity

---

## 🎉 ¡Proyecto Completado!

Si tienes alguna pregunta o problema, revisa la sección de **Solución de Problemas** o consulta los **Recursos Adicionales**.

**¡Happy Coding! 🚀**