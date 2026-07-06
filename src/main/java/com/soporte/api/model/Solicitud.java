package com.soporte.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Solicitud {

    private Long id;
    private String titulo;
    private String descripcion;
    private EstadoSolicitud estado;
    private LocalDateTime fechaCreacion;

    private Long clienteId;
    private Long tecnicoId;
}
