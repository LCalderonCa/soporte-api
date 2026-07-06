package com.soporte.api.dto;

import com.soporte.api.model.EstadoSolicitud;
import jakarta.validation.constraints.NotNull;

// Se usa para actualizar solo el estado de una solicitud, ej: PATCH /solicitudes/{id}/estado
public record CambioEstadoDTO(
        @NotNull(message = "El nuevo estado es obligatorio")
        EstadoSolicitud estado
) {
}
