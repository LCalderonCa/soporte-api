package com.soporte.api.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

// Formato unico de error que devuelve la API, para que el consumidor
// siempre reciba la misma estructura sin importar el tipo de fallo
@Getter
public class ErrorResponse {

    private final LocalDateTime fecha = LocalDateTime.now();

    @Setter
    private int status;
    @Setter
    private String error;
    @Setter
    private String mensaje;
    @Setter
    private String ruta;
    @Setter
    private List<String> detalles;

    public ErrorResponse() {
    }

    public ErrorResponse(int status, String error, String mensaje, String ruta, List<String> detalles) {
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
        this.ruta = ruta;
        this.detalles = detalles;
    }
}
