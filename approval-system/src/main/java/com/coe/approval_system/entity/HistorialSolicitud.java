package com.coe.approval_system.entity;

import java.time.LocalDateTime;
import com.coe.approval_system.enums.AccionHistorial;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "historial_solicitud")
@Getter
@Setter
public class HistorialSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHora;

    @Enumerated(EnumType.STRING)
    private AccionHistorial accion;

    private String comentario;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Solicitud solicitud;
}
