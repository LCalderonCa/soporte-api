package com.soporte.api.controller;

import com.soporte.api.dto.CambioEstadoDTO;
import com.soporte.api.dto.SolicitudRequestDTO;
import com.soporte.api.dto.SolicitudResponseDTO;
import com.soporte.api.model.Solicitud;
import com.soporte.api.service.SolicitudService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/solicitudes")
@Tag(name = "Solicitudes", description = "Registro, consulta y seguimiento de solicitudes de soporte tecnico")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @Operation(summary = "Listar todas las solicitudes")
    @GetMapping
    public ResponseEntity<List<SolicitudResponseDTO>> listar() {
        List<SolicitudResponseDTO> lista = solicitudService.listarTodas().stream()
                .map(this::aDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

    @Operation(summary = "Buscar una solicitud por su id")
    @GetMapping("/{id}")
    public ResponseEntity<SolicitudResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(aDto(solicitudService.buscarPorId(id)));
    }

    @Operation(summary = "Registrar una nueva solicitud de soporte")
    @PostMapping
    public ResponseEntity<SolicitudResponseDTO> crear(@Valid @RequestBody SolicitudRequestDTO dto) {
        Solicitud creada = solicitudService.crear(aEntidad(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(aDto(creada));
    }

    @Operation(summary = "Actualizar titulo, descripcion, cliente o tecnico de una solicitud")
    @PutMapping("/{id}")
    public ResponseEntity<SolicitudResponseDTO> actualizar(@PathVariable Long id,
                                                            @Valid @RequestBody SolicitudRequestDTO dto) {
        Solicitud actualizada = solicitudService.actualizar(id, aEntidad(dto));
        return ResponseEntity.ok(aDto(actualizada));
    }

    @Operation(summary = "Cambiar el estado de una solicitud (ej. PENDIENTE -> EN_PROCESO)")
    @PatchMapping("/{id}/estado")
    public ResponseEntity<SolicitudResponseDTO> cambiarEstado(@PathVariable Long id,
                                                               @Valid @RequestBody CambioEstadoDTO dto) {
        Solicitud actualizada = solicitudService.cambiarEstado(id, dto.estado());
        return ResponseEntity.ok(aDto(actualizada));
    }

    @Operation(summary = "Eliminar una solicitud")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private SolicitudResponseDTO aDto(Solicitud s) {
        return new SolicitudResponseDTO(
                s.getId(), s.getTitulo(), s.getDescripcion(), s.getEstado(),
                s.getFechaCreacion(), s.getClienteId(), s.getTecnicoId()
        );
    }

    private Solicitud aEntidad(SolicitudRequestDTO dto) {
        Solicitud solicitud = new Solicitud();
        solicitud.setTitulo(dto.titulo());
        solicitud.setDescripcion(dto.descripcion());
        solicitud.setClienteId(dto.clienteId());
        solicitud.setTecnicoId(dto.tecnicoId());
        return solicitud;
    }
}
