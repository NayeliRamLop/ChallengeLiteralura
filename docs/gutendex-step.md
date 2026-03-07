# Paso 2 - Consultas a la API Gutendex

Este paso consiste en entender como consultar libros en Gutendex sin clave API.

## Endpoint base

- `https://gutendex.com/books`

## Parametros mas usados

- `search`: busca por texto libre (titulo, autor, etc.)
- `languages`: filtra por idioma (ejemplo `en`, `es`, `fr`)
- `topic`: filtra por tema (ejemplo `children`, `fiction`)
- `ids`: filtra por ids concretos (separados por coma)
- `mime_type`: filtra por tipo de formato (ejemplo `text/plain`)
- `page`: navegacion paginada

## Ejemplos rapidos en navegador

- `https://gutendex.com/books?search=dostoevsky`
- `https://gutendex.com/books?languages=es`
- `https://gutendex.com/books?topic=fiction`
- `https://gutendex.com/books?ids=84,1342`
- `https://gutendex.com/books?search=quijote&languages=es`

## Ejemplos en PowerShell

```powershell
# Buscar por titulo o autor
Invoke-RestMethod "https://gutendex.com/books?search=quijote"

# Filtrar por idioma espanol
Invoke-RestMethod "https://gutendex.com/books?languages=es"

# Combinar filtros
Invoke-RestMethod "https://gutendex.com/books?search=borges&languages=es"
```

## Estructura de respuesta (resumen)

La API devuelve un JSON con:

- `count`: total de resultados
- `next`: URL de la siguiente pagina
- `previous`: URL de pagina anterior
- `results`: lista de libros

Cada libro incluye campos como:

- `id`
- `title`
- `authors` (lista de autores)
- `languages`
- `download_count`
- `formats` (mapa de formatos y links de descarga)

## Nota para LiterAlura

Para el flujo del challenge, normalmente se usa:

1. Buscar libro por nombre con `search`.
2. Tomar el primer resultado de `results`.
3. Guardar autor/libro en PostgreSQL.
4. Evitar duplicados por `id` de Gutendex o por titulo normalizado.
