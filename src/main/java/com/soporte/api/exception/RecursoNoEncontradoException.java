package com.soporte.api.exception;

// Se lanza cuando se busca por id un recurso que no existe (solicitud, cliente o tecnico)
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
