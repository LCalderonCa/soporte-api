package com.soporte.api.controller;

import com.soporte.api.dto.TecnicoDTO;
import com.soporte.api.model.Tecnico;
import com.soporte.api.service.TecnicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tecnicos")
@Tag(name = "Tecnicos", description = "Registro y consulta de tecnicos de soporte")
public class TecnicoController {

    private final TecnicoService tecnicoService;

    public TecnicoController(TecnicoService tecnicoService) {
        this.tecnicoService = tecnicoService;
    }

    @Operation(summary = "Listar todos los tecnicos registrados")
    @GetMapping
    public ResponseEntity<List<TecnicoDTO>> listar() {
        List<TecnicoDTO> lista = tecnicoService.listarTodos().stream()
                .map(this::aDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

    @Operation(summary = "Buscar un tecnico por su id")
    @GetMapping("/{id}")
    public ResponseEntity<TecnicoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(aDto(tecnicoService.buscarPorId(id)));
    }

    @Operation(summary = "Registrar un nuevo tecnico")
    @PostMapping
    public ResponseEntity<TecnicoDTO> crear(@Valid @RequestBody TecnicoDTO dto) {
        Tecnico creado = tecnicoService.crear(aEntidad(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(aDto(creado));
    }

    @Operation(summary = "Actualizar los datos de un tecnico existente")
    @PutMapping("/{id}")
    public ResponseEntity<TecnicoDTO> actualizar(@PathVariable Long id, @Valid @RequestBody TecnicoDTO dto) {
        Tecnico actualizado = tecnicoService.actualizar(id, aEntidad(dto));
        return ResponseEntity.ok(aDto(actualizado));
    }

    @Operation(summary = "Eliminar un tecnico")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tecnicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private TecnicoDTO aDto(Tecnico tecnico) {
        return new TecnicoDTO(tecnico.getId(), tecnico.getNombre(), tecnico.getEspecialidad(), tecnico.isDisponible());
    }

    private Tecnico aEntidad(TecnicoDTO dto) {
        return new Tecnico(dto.id(), dto.nombre(), dto.especialidad(), dto.disponible());
    }
}
