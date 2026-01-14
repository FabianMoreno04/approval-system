package com.coe.approval_system.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SolicitudPendienteResponse {

    private UUID id;
    private String titulo;
    private String solicitante;
    private String tipoSolicitud;
    private LocalDateTime fechaCreacion;
}
