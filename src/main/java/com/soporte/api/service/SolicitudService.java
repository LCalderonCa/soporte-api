package com.soporte.api.service;

import com.soporte.api.model.EstadoSolicitud;
import com.soporte.api.model.Solicitud;
import java.util.List;

public interface SolicitudService {

    List<Solicitud> listarTodas();

    Solicitud buscarPorId(Long id);

    Solicitud crear(Solicitud solicitud);

    Solicitud actualizar(Long id, Solicitud solicitud);

    Solicitud cambiarEstado(Long id, EstadoSolicitud nuevoEstado);

    void eliminar(Long id);
}
