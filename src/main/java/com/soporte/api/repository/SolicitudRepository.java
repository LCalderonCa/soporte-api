package com.soporte.api.repository;

import com.soporte.api.model.Solicitud;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SolicitudRepository {

    private final Map<Long, Solicitud> registros = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong(0);

    public Solicitud save(Solicitud solicitud) {
        if (solicitud.getId() == null) {
            solicitud.setId(contadorId.incrementAndGet());
        }
        registros.put(solicitud.getId(), solicitud);
        return solicitud;
    }

    public Optional<Solicitud> findById(Long id) {
        return Optional.ofNullable(registros.get(id));
    }

    public List<Solicitud> findAll() {
        return new ArrayList<>(registros.values());
    }

    public boolean existsById(Long id) {
        return registros.containsKey(id);
    }

    public void deleteById(Long id) {
        registros.remove(id);
    }
}
