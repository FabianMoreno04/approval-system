package com.coe.approval_system.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.coe.approval_system.dto.NotificacionResponse;
import com.coe.approval_system.entity.Notificacion;
import com.coe.approval_system.entity.Usuario;
import com.coe.approval_system.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository notificacionRepo;

    public void notificar(Usuario usuario, String mensaje) {

        Notificacion n = new Notificacion();
        n.setUsuario(usuario);
        n.setMensaje(mensaje);
        n.setLeida(false);
        n.setFechaCreacion(LocalDateTime.now());

        notificacionRepo.save(n);
    }

    public List<NotificacionResponse> obtenerPendientes(String username) {

        return notificacionRepo
                .findByUsuarioUsernameAndLeidaFalse(username)
                .stream()
                .map(n -> {
                    NotificacionResponse dto = new NotificacionResponse();
                    dto.setId(n.getId());
                    dto.setMensaje(n.getMensaje());
                    dto.setFechaCreacion(n.getFechaCreacion());
                    return dto;
                }).toList();
    }

    public void marcarComoLeida(Long id) {
        Notificacion n = notificacionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificación no encontrada"));
        n.setLeida(true);
        notificacionRepo.save(n);
    }
}
