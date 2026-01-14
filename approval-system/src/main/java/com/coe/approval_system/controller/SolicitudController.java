package com.coe.approval_system.controller;

import java.util.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coe.approval_system.dto.*;
import com.coe.approval_system.service.SolicitudService;
import com.coe.approval_system.service.TiposSolicitudService;
import com.coe.approval_system.service.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/solicitudes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SolicitudController {

    private final SolicitudService service;
    private final UsuarioService usuarioService;
    private final TiposSolicitudService tiposSolicitudService;

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody CrearSolicitudRequest request) {
        return ResponseEntity.ok(service.crearSolicitud(request));
    }

    // listar usuarios
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    // listar Tipos Solicitud
    @GetMapping("/tipos")
    public ResponseEntity<?> listarTipos() {
        return ResponseEntity.ok(tiposSolicitudService.listarTiposSolicitud());
    }

    @PostMapping("/{id}/aprobar")
    public ResponseEntity<?> aprobar(@PathVariable UUID id,
            @RequestBody AccionSolicitudRequest request) {
        service.aprobar(id, request);
        return ResponseEntity.ok("Solicitud aprobada");
    }

    @PostMapping("/{id}/rechazar")
    public ResponseEntity<?> rechazar(@PathVariable UUID id,
            @RequestBody AccionSolicitudRequest request) {
        service.rechazar(id, request);
        return ResponseEntity.ok("Solicitud rechazada");
    }

    @GetMapping("/historial")
    public ResponseEntity<List<SolicitudDetalleResponse>> historialTodas() {
        List<SolicitudDetalleResponse> solicitudes = service.listarTodas();
        return ResponseEntity.ok(solicitudes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable UUID id) {
        return ResponseEntity.ok(service.obtenerDetalle(id));
    }

    // listar Solicitudes Pendientes
    @GetMapping("/pendientes/{username}")
    public ResponseEntity<?> pendientes(@PathVariable String username) {
        return ResponseEntity.ok(service.pendientesPorResponsable(username));
    }

}
