package com.challengeliteralura.service;

import java.util.List;
import java.util.Map;

public record RespuestaHttp(
        int codigoEstado,
        Map<String, List<String>> headers,
        String cuerpo
) {
}
