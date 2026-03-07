package com.challengeliteralura.service;

import com.challengeliteralura.dto.DatosAutor;
import com.challengeliteralura.dto.DatosLibro;
import com.challengeliteralura.dto.DatosRespuestaGutendex;
import com.challengeliteralura.model.Autor;
import com.challengeliteralura.model.Libro;
import com.challengeliteralura.repository.AutorRepository;
import com.challengeliteralura.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class CatalogoService {

    private final GutendexClient gutendexClient;
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public CatalogoService(GutendexClient gutendexClient, LibroRepository libroRepository, AutorRepository autorRepository) {
        this.gutendexClient = gutendexClient;
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional
    public String buscarYGuardarPrimerResultado(String tituloBuscado) {
        DatosRespuestaGutendex respuesta = gutendexClient.buscarDatosPorTitulo(tituloBuscado);
        List<DatosLibro> resultados = respuesta.getLibros();

        if (resultados == null || resultados.isEmpty()) {
            return "No se encontraron resultados para: " + tituloBuscado;
        }

        DatosLibro primerLibro = resultados.get(0);
        if (primerLibro.getId() == null) {
            return "No se pudo procesar el primer resultado (sin id de API).";
        }

        if (libroRepository.findByGutendexId(primerLibro.getId()).isPresent()) {
            return "El libro ya estaba registrado: " + primerLibro.getTitulo();
        }

        Autor autor = obtenerOCrearAutor(primerLibro);
        String idioma = obtenerPrimerIdioma(primerLibro);
        Integer descargas = primerLibro.getNumeroDescargas() == null ? 0 : primerLibro.getNumeroDescargas();
        String titulo = primerLibro.getTitulo() == null ? "(sin titulo)" : primerLibro.getTitulo();

        Libro libro = new Libro(titulo, primerLibro.getId(), idioma, descargas, autor);
        libroRepository.save(libro);

        return "Libro guardado: " + libro.getTitulo();
    }

    public List<Libro> listarTodosLosLibros() {
        return libroRepository.findAll();
    }

    public List<Libro> listarLibrosPorIdioma(String idioma) {
        return libroRepository.findByIdiomaIgnoreCase(idioma);
    }

    public Map<String, Long> obtenerCantidadLibrosPorIdiomasBase() {
        return Stream.of("es", "en", "fr", "pt")
                .collect(Collectors.toMap(
                        idioma -> idioma,
                        idioma -> {
                            Long cantidad = libroRepository.countByIdiomaIgnoreCase(idioma);
                            return cantidad == null ? 0L : cantidad;
                        },
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    public List<Autor> listarTodosLosAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosEnAnio(Integer anio) {
        return autorRepository
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqualOrAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(
                        anio, anio, anio
                );
    }

    private Autor obtenerOCrearAutor(DatosLibro libroDTO) {
        DatosAutor autorDTO = (libroDTO.getAutores() == null || libroDTO.getAutores().isEmpty())
                ? null
                : libroDTO.getAutores().get(0);

        if (autorDTO == null || autorDTO.getNombre() == null || autorDTO.getNombre().isBlank()) {
            return autorRepository.findByNombreIgnoreCase("Autor desconocido")
                    .orElseGet(() -> autorRepository.save(new Autor("Autor desconocido", null, null)));
        }

        return autorRepository.findByNombreIgnoreCase(autorDTO.getNombre())
                .orElseGet(() -> autorRepository.save(new Autor(
                        autorDTO.getNombre(),
                        autorDTO.getAnioNacimiento(),
                        autorDTO.getAnioFallecimiento()
                )));
    }

    private String obtenerPrimerIdioma(DatosLibro libroDTO) {
        if (libroDTO.getIdiomas() == null || libroDTO.getIdiomas().isEmpty()) {
            return "desconocido";
        }
        return libroDTO.getIdiomas().get(0);
    }
}
