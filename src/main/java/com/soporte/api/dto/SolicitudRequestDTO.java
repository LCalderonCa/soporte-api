package com.soporte.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SolicitudRequestDTO(

        @NotBlank(message = "El titulo es obligatorio")
        @Size(max = 100, message = "El titulo no debe superar los 100 caracteres")
        String titulo,

        @NotBlank(message = "La descripcion es obligatoria")
        @Size(max = 500, message = "La descripcion no debe superar los 500 caracteres")
        String descripcion,

        @NotNull(message = "El id del cliente es obligatorio")
        Long clienteId,

        // El tecnico puede asignarse despues, por eso no es obligatorio
        Long tecnicoId
) {
}
