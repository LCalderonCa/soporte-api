package com.soporte.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tecnico {

    private Long id;
    private String nombre;
    private String especialidad;
    private boolean disponible;
}
