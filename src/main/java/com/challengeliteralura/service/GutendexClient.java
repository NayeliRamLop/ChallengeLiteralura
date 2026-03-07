package com.challengeliteralura.service;

import com.challengeliteralura.dto.DatosRespuestaGutendex;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class GutendexClient {

    private static final String URL_BASE = "https://gutendex.com/books";

    private final ConsumoAPI consumoAPI;
    private final ConvierteDatos conversor;

    public GutendexClient(ConsumoAPI consumoAPI, ConvierteDatos conversor) {
        this.consumoAPI = consumoAPI;
        this.conversor = conversor;
    }

    public RespuestaHttp buscarPorTitulo(String titulo) {
        String query = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
        String url = URL_BASE + "?search=" + query;
        return consumoAPI.obtenerRespuesta(url);
    }

    public DatosRespuestaGutendex buscarDatosPorTitulo(String titulo) {
        RespuestaHttp respuesta = buscarPorTitulo(titulo);
        return conversor.obtenerDatos(respuesta.cuerpo(), DatosRespuestaGutendex.class);
    }
}
