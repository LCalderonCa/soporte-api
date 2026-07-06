package com.soporte.api.service.impl;

import com.soporte.api.exception.RecursoNoEncontradoException;
import com.soporte.api.model.Tecnico;
import com.soporte.api.repository.TecnicoRepository;
import com.soporte.api.service.TecnicoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TecnicoServiceImpl implements TecnicoService {

    private final TecnicoRepository tecnicoRepository;

    public TecnicoServiceImpl(TecnicoRepository tecnicoRepository) {
        this.tecnicoRepository = tecnicoRepository;
    }

    @Override
    public List<Tecnico> listarTodos() {
        return tecnicoRepository.findAll();
    }

    @Override
    public Tecnico buscarPorId(Long id) {
        return tecnicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un tecnico con id " + id));
    }

    @Override
    public Tecnico crear(Tecnico tecnico) {
        tecnico.setId(null);
        return tecnicoRepository.save(tecnico);
    }

    @Override
    public Tecnico actualizar(Long id, Tecnico tecnico) {
        Tecnico existente = buscarPorId(id);
        existente.setNombre(tecnico.getNombre());
        existente.setEspecialidad(tecnico.getEspecialidad());
        existente.setDisponible(tecnico.isDisponible());
        return tecnicoRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        tecnicoRepository.deleteById(id);
    }
}
