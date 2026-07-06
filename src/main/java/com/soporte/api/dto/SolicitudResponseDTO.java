package com.soporte.api.dto;

import com.soporte.api.model.EstadoSolicitud;

import java.time.LocalDateTime;

public record SolicitudResponseDTO(
        Long id,
        String titulo,
        String descripcion,
        EstadoSolicitud estado,
        LocalDateTime fechaCreacion,
        Long clienteId,
        Long tecnicoId
) {
}
