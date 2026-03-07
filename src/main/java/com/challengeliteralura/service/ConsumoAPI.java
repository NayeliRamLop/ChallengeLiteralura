package com.challengeliteralura.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class ConsumoAPI {

    private final HttpClient client;

    public ConsumoAPI() {
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public String obtenerDatos(String url) {
        return obtenerRespuesta(url).cuerpo();
    }

    public RespuestaHttp obtenerRespuesta(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .timeout(Duration.ofSeconds(15))
                .header("Accept", "application/json")
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new RespuestaHttp(
                    response.statusCode(),
                    response.headers().map(),
                    response.body()
            );
        } catch (IOException e) {
            throw new RuntimeException("Error de I/O al consultar la API: " + url, e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Solicitud interrumpida al consultar la API: " + url, e);
        }
    }
}
