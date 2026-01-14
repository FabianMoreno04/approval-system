package com.coe.approval_system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coe.approval_system.service.NotificacionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService service;

    @GetMapping("/pendientes/{username}")
    public ResponseEntity<?> pendientes(@PathVariable String username) {
        return ResponseEntity.ok(service.obtenerPendientes(username));
    }

    @PostMapping("/{id}/leida")
    public ResponseEntity<?> marcarLeida(@PathVariable Long id) {
        service.marcarComoLeida(id);
        return ResponseEntity.ok("Notificación marcada como leída");
    }
}
