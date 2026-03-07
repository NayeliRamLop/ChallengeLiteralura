# Challenge LiterAlura

Aplicacion de consola en Java/Spring Boot para consultar libros desde la API de Gutendex, almacenarlos en PostgreSQL y ejecutar consultas sobre libros y autores.

## Objetivo

Construir un catalogo de libros y autores con persistencia, usando:

- Consumo de API REST (`HttpClient`)
- Conversion de JSON a objetos Java (`Jackson`)
- Persistencia con `Spring Data JPA` + `PostgreSQL`
- Interaccion por menu en consola (`CommandLineRunner` + `Scanner`)

## Stack

- Java 17+
- Spring Boot 3.2.3
- Maven 4+
- PostgreSQL 16+
- Jackson Databind 2.16.2

## API utilizada

- Gutendex: https://gutendex.com/
- Repositorio oficial: https://github.com/garethbjohnson/gutendex
- Guia local de consultas: `docs/gutendex-step.md`

## Funcionalidades implementadas

1. Buscar libro por titulo y guardar el primer resultado de la API.
2. Listar todos los libros guardados.
3. Listar libros por idioma.
4. Listar autores.
5. Listar autores vivos en un año determinado.
6. Mostrar estadisticas de cantidad de libros por idioma (`es`, `en`, `fr`, `pt`).

## Reglas aplicadas del desafio

- De cada libro se conserva:
  - Titulo
  - Autor
  - Idioma
  - Numero de descargas
- Se toma solo el primer idioma de la lista recibida.
- Se toma solo el primer autor de la lista recibida.
- Al guardar libro, se guarda/relaciona tambien su autor.

## Modelo de datos

- `Autor` (1) ---- (N) `Libro`
- Un `Libro` referencia un `Autor` por clave foranea.

## Estructura principal del proyecto

- `model/`
  - `Autor.java`
  - `Libro.java`
- `repository/`
  - `AutorRepository.java`
  - `LibroRepository.java`
- `service/`
  - `ConsumoAPI.java`
  - `GutendexClient.java`
  - `ConvierteDatos.java`
  - `CatalogoService.java`
- `principal/`
  - `Principal.java` (menu de consola)
- `dto/`
  - `DatosRespuestaGutendex.java`
  - `DatosLibro.java`
  - `DatosAutor.java`

## Configuracion

Editar `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/literalura
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

Si tu PostgreSQL usa otro puerto, cambia `5433` por el que corresponda.

## Ejecucion

```bash
mvn spring-boot:run
```

## Menu de la aplicacion

```text
1 - Buscar libro por titulo y guardar primer resultado
2 - Listar todos los libros guardados
3 - Listar libros por idioma
4 - Listar autores
5 - Listar autores vivos en un año
6 - Estadisticas de cantidad de libros por idioma
0 - Salir
```

## Consultas derivadas destacadas (Spring Data JPA)

- `findByIdiomaIgnoreCase(...)`
- `countByIdiomaIgnoreCase(...)`
- Consulta derivada para autores vivos en un año (rango entre nacimiento y fallecimiento, incluyendo fallecimiento nulo).

## Validaciones incluidas

- Manejo de opcion invalida en menu.
- Manejo de año invalido para consulta de autores vivos.
- Manejo de titulo vacio en busqueda.
- Evitar duplicados de libro por `gutendexId`.

## Estado

Desafio implementado hasta los puntos funcionales de:

- Integracion API
- Persistencia en BD
- Consultas de libros/autores
- Estadisticas por idioma
