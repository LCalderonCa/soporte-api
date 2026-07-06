package com.soporte.api.dto;

import jakarta.validation.constraints.NotBlank;

public record TecnicoDTO(

        Long id,

        @NotBlank(message = "El nombre del tecnico es obligatorio")
        String nombre,

        @NotBlank(message = "La especialidad es obligatoria")
        String especialidad,

        boolean disponible
) {
}
