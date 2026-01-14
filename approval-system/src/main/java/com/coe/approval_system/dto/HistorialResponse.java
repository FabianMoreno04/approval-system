package com.coe.approval_system.dto;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HistorialResponse {

    private LocalDateTime fechaHora;
    private String accion;
    private String usuario;
    private String comentario;
}
