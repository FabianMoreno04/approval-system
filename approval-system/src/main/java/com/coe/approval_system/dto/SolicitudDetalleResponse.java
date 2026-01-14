package com.coe.approval_system.dto;

import java.time.LocalDateTime;
import java.util.*;
import com.coe.approval_system.enums.EstadoSolicitud;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudDetalleResponse {

    private UUID id;
    private String titulo;
    private String descripcion;
    private EstadoSolicitud estado;
    private LocalDateTime fechaCreacion;

    private String solicitante;
    private String responsable;
    private String tipoSolicitud;

    private List<HistorialResponse> historial;
}
