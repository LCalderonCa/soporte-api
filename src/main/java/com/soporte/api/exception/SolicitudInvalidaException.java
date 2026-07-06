package com.soporte.api.exception;

// Se lanza cuando se intenta hacer una operacion que rompe una regla de negocio,
// por ejemplo asignar un tecnico que ya esta ocupado
public class SolicitudInvalidaException extends RuntimeException {

    public SolicitudInvalidaException(String mensaje) {
        super(mensaje);
    }
}
