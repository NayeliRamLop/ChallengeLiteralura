package com.challengeliteralura.principal;

import com.challengeliteralura.dto.DatosLibro;
import com.challengeliteralura.dto.DatosRespuestaGutendex;
import com.challengeliteralura.service.GutendexClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConditionalOnProperty(name = "literalura.demo.conversion.enabled", havingValue = "true")
public class DemoConversionRunner implements CommandLineRunner {

    private final GutendexClient gutendexClient;

    public DemoConversionRunner(GutendexClient gutendexClient) {
        this.gutendexClient = gutendexClient;
    }

    @Override
    public void run(String... args) {
        DatosRespuestaGutendex respuesta = gutendexClient.buscarDatosPorTitulo("don quijote");
        List<DatosLibro> libros = respuesta.getLibros();

        if (libros == null || libros.isEmpty()) {
            System.out.println("No se encontraron libros para la busqueda.");
            return;
        }

        System.out.println("Total reportado por API: " + respuesta.getTotal());
        System.out.println("Mostrando primeros resultados convertidos:");

        libros.stream()
                .limit(3)
                .forEach(libro -> {
                    System.out.println(libro);
                    if (libro.getAutores() != null) {
                        libro.getAutores().forEach(autor -> System.out.println("  Autor -> " + autor));
                    }
                });
    }
}
