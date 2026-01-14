package com.coe.approval_system.entity;

import com.coe.approval_system.enums.EstadoSolicitud;
import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "solicitudes")
@Getter
@Setter
public class Solicitud {

    @Id
    @GeneratedValue
    private UUID id;

    private String titulo;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoSolicitud estado;

    private LocalDateTime fechaCreacion;

    @ManyToOne
    private Usuario solicitante;

    @ManyToOne
    private Usuario responsable;

    @ManyToOne
    private TipoSolicitud tipoSolicitud;
}
