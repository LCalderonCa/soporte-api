package com.soporte.api.repository;

import com.soporte.api.model.Cliente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ClienteRepository {

    private final Map<Long, Cliente> registros = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong(0);

    public Cliente save(Cliente cliente) {
        if (cliente.getId() == null) {
            cliente.setId(contadorId.incrementAndGet());
        }
        registros.put(cliente.getId(), cliente);
        return cliente;
    }

    public Optional<Cliente> findById(Long id) {
        return Optional.ofNullable(registros.get(id));
    }

    public List<Cliente> findAll() {
        return new ArrayList<>(registros.values());
    }

    public boolean existsById(Long id) {
        return registros.containsKey(id);
    }

    public void deleteById(Long id) {
        registros.remove(id);
    }
}
