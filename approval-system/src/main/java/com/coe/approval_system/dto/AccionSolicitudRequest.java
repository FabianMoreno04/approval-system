package com.coe.approval_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccionSolicitudRequest {

    @NotBlank
    private String usuario;

    private String comentario;
}
