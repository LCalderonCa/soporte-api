package com.soporte.api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Solicitudes de Soporte Tecnico",
                version = "1.0.0",
                description = "API RESTful para registrar, consultar, actualizar y eliminar solicitudes de soporte tecnico. "
                        + "Persistencia simulada en memoria (sin base de datos)."
        )
)
public class OpenApiConfig {
}
