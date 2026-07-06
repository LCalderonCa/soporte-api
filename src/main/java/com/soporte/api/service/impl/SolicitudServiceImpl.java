package com.soporte.api.service.impl;

import com.soporte.api.exception.RecursoNoEncontradoException;
import com.soporte.api.model.EstadoSolicitud;
import com.soporte.api.model.Solicitud;
import com.soporte.api.repository.SolicitudRepository;
import com.soporte.api.service.ClienteService;
import com.soporte.api.service.SolicitudService;
import com.soporte.api.service.TecnicoService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final ClienteService clienteService;
    private final TecnicoService tecnicoService;

    // Se inyectan los otros servicios (no sus repositorios) para validar que el
    // cliente y el tecnico existan, respetando la capa de servicios de cada uno
    public SolicitudServiceImpl(SolicitudRepository solicitudRepository,
                                 ClienteService clienteService,
                                 TecnicoService tecnicoService) {
        this.solicitudRepository = solicitudRepository;
        this.clienteService = clienteService;
        this.tecnicoService = tecnicoService;
    }

    @Override
    public List<Solicitud> listarTodas() {
        return solicitudRepository.findAll();
    }

    @Override
    public Solicitud buscarPorId(Long id) {
        return solicitudRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe una solicitud con id " + id));
    }

    @Override
    public Solicitud crear(Solicitud solicitud) {
        // Se valida que el cliente exista (lanza RecursoNoEncontradoException si no)
        clienteService.buscarPorId(solicitud.getClienteId());

        if (solicitud.getTecnicoId() != null) {
            tecnicoService.buscarPorId(solicitud.getTecnicoId());
        }

        solicitud.setId(null);
        solicitud.setEstado(EstadoSolicitud.PENDIENTE);
        solicitud.setFechaCreacion(LocalDateTime.now());
        return solicitudRepository.save(solicitud);
    }

    @Override
    public Solicitud actualizar(Long id, Solicitud solicitud) {
        Solicitud existente = buscarPorId(id);

        clienteService.buscarPorId(solicitud.getClienteId());
        if (solicitud.getTecnicoId() != null) {
            tecnicoService.buscarPorId(solicitud.getTecnicoId());
        }

        existente.setTitulo(solicitud.getTitulo());
        existente.setDescripcion(solicitud.getDescripcion());
        existente.setClienteId(solicitud.getClienteId());
        existente.setTecnicoId(solicitud.getTecnicoId());
        return solicitudRepository.save(existente);
    }

    @Override
    public Solicitud cambiarEstado(Long id, EstadoSolicitud nuevoEstado) {
        Solicitud existente = buscarPorId(id);
        existente.setEstado(nuevoEstado);
        return solicitudRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        solicitudRepository.deleteById(id);
    }
}
