package com.challengeliteralura.principal;

import com.challengeliteralura.model.Autor;
import com.challengeliteralura.model.Libro;
import com.challengeliteralura.service.CatalogoService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Component
public class Principal {

    private final CatalogoService catalogoService;
    private final Scanner scanner = new Scanner(System.in);

    public Principal(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public void mostrarMenu() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("""

                    ==============================
                    LiterAlura - Menu principal
                    ==============================
                    1 - Buscar libro por titulo y guardar primer resultado
                    2 - Listar todos los libros guardados
                    3 - Listar libros por idioma
                    4 - Listar autores
                    5 - Listar autores vivos en un año
                    6 - Estadisticas de cantidad de libros por idioma
                    0 - Salir
                    """);

            System.out.print("Selecciona una opcion: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1 -> buscarYGuardarLibro();
                case 2 -> listarTodosLosLibros();
                case 3 -> listarLibrosPorIdioma();
                case 4 -> listarTodosLosAutores();
                case 5 -> listarAutoresVivosPorAnio();
                case 6 -> mostrarEstadisticasIdiomas();
                case 0 -> System.out.println("Saliendo de la aplicacion.");
                default -> System.out.println("Opcion invalida. Intenta de nuevo.");
            }
        }
    }

    private int leerOpcion() {
        String entrada = scanner.nextLine();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void buscarYGuardarLibro() {
        System.out.print("Escribe el titulo a buscar: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Debes escribir un titulo valido.");
            return;
        }

        try {
            String mensaje = catalogoService.buscarYGuardarPrimerResultado(titulo);
            System.out.println(mensaje);
        } catch (RuntimeException e) {
            System.out.println("Error al buscar/guardar libro: " + e.getMessage());
        }
    }

    private void listarTodosLosLibros() {
        List<Libro> libros = catalogoService.listarTodosLosLibros();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        System.out.println("Libros registrados:");
        libros.forEach(this::imprimirLibro);
    }

    private void listarLibrosPorIdioma() {
        System.out.print("Escribe el idioma (ej: en, es, fr): ");
        String idioma = scanner.nextLine().trim();
        if (idioma.isEmpty()) {
            System.out.println("Debes escribir un idioma valido.");
            return;
        }

        List<Libro> libros = catalogoService.listarLibrosPorIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados en idioma: " + idioma);
            return;
        }

        System.out.println("Libros en idioma '" + idioma + "':");
        libros.forEach(this::imprimirLibro);
    }

    private void listarTodosLosAutores() {
        List<Autor> autores = catalogoService.listarTodosLosAutores();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }

        System.out.println("Autores registrados:");
        autores.forEach(this::imprimirAutor);
    }

    private void listarAutoresVivosPorAnio() {
        Integer anio = leerAnioValido();
        if (anio == null) {
            return;
        }

        List<Autor> autores = catalogoService.listarAutoresVivosEnAnio(anio);
        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en el año " + anio + ".");
            return;
        }

        System.out.println("Autores vivos en el año " + anio + ":");
        autores.forEach(this::imprimirAutor);
    }

    private Integer leerAnioValido() {
        while (true) {
            System.out.print("Escribe el año a consultar (ej: 1950, 0 para cancelar): ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equals("0")) {
                System.out.println("Operacion cancelada.");
                return null;
            }

            try {
                int anio = Integer.parseInt(entrada);
                if (anio > 0) {
                    return anio;
                }
            } catch (NumberFormatException ignored) {
                // Se maneja con mensaje de error abajo.
            }

            System.out.println("Entrada invalida. Debes ingresar un año numerico positivo.");
        }
    }

    private void mostrarEstadisticasIdiomas() {
        Map<String, Long> estadisticas = catalogoService.obtenerCantidadLibrosPorIdiomasBase();
        System.out.println("Cantidad de libros por idioma:");
        estadisticas.forEach((idioma, cantidad) ->
                System.out.println("Idioma '" + idioma + "': " + cantidad + " libro(s)"));
    }

    private void imprimirLibro(Libro libro) {
        System.out.println("Libro: " + libro.getTitulo());
        System.out.println("Autor: " + (libro.getAutor() == null ? "Desconocido" : libro.getAutor().getNombre()));
        System.out.println("Idioma: " + libro.getIdioma());
        System.out.println("Descargas: " + libro.getNumeroDescargas());
        System.out.println("ID API: " + libro.getGutendexId());
        System.out.println("------------------------------");
    }

    private void imprimirAutor(Autor autor) {
        System.out.println("Autor: " + autor.getNombre());
        System.out.println("Nacimiento: " + (autor.getAnioNacimiento() == null ? "Desconocido" : autor.getAnioNacimiento()));
        System.out.println("Fallecimiento: " + (autor.getAnioFallecimiento() == null ? "N/A" : autor.getAnioFallecimiento()));
        System.out.println("------------------------------");
    }
}
