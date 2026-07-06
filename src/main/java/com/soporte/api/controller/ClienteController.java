package com.soporte.api.controller;

import com.soporte.api.dto.ClienteDTO;
import com.soporte.api.model.Cliente;
import com.soporte.api.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Registro y consulta de clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Operation(summary = "Listar todos los clientes registrados")
    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listar() {
        List<ClienteDTO> lista = clienteService.listarTodos().stream()
                .map(this::aDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

    @Operation(summary = "Buscar un cliente por su id")
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(aDto(clienteService.buscarPorId(id)));
    }

    @Operation(summary = "Registrar un nuevo cliente")
    @PostMapping
    public ResponseEntity<ClienteDTO> crear(@Valid @RequestBody ClienteDTO dto) {
        Cliente creado = clienteService.crear(aEntidad(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(aDto(creado));
    }

    @Operation(summary = "Actualizar los datos de un cliente existente")
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ClienteDTO dto) {
        Cliente actualizado = clienteService.actualizar(id, aEntidad(dto));
        return ResponseEntity.ok(aDto(actualizado));
    }

    @Operation(summary = "Eliminar un cliente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private ClienteDTO aDto(Cliente cliente) {
        return new ClienteDTO(cliente.getId(), cliente.getNombre(), cliente.getCorreo(), cliente.getTelefono());
    }

    private Cliente aEntidad(ClienteDTO dto) {
        return new Cliente(dto.id(), dto.nombre(), dto.correo(), dto.telefono());
    }
}
