package com.coe.approval_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CrearSolicitudRequest {

    @NotBlank
    private String titulo;

    @NotBlank
    private String descripcion;

    @NotBlank
    private String solicitante;

    @NotBlank
    private String responsable;

    @NotBlank
    private String tipoSolicitudNombre;
}
