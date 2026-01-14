package com.coe.approval_system.dto;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificacionResponse {

    private Long id;
    private String mensaje;
    private LocalDateTime fechaCreacion;
}
