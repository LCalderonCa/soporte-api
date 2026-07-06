package com.soporte.api.repository;

import com.soporte.api.model.Tecnico;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TecnicoRepository {

    private final Map<Long, Tecnico> registros = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong(0);

    public Tecnico save(Tecnico tecnico) {
        if (tecnico.getId() == null) {
            tecnico.setId(contadorId.incrementAndGet());
        }
        registros.put(tecnico.getId(), tecnico);
        return tecnico;
    }

    public Optional<Tecnico> findById(Long id) {
        return Optional.ofNullable(registros.get(id));
    }

    public List<Tecnico> findAll() {
        return new ArrayList<>(registros.values());
    }

    public boolean existsById(Long id) {
        return registros.containsKey(id);
    }

    public void deleteById(Long id) {
        registros.remove(id);
    }
}
