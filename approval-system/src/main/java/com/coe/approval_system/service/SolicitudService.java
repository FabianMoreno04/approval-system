package com.coe.approval_system.service;

import java.time.LocalDateTime;
import java.util.*;
import org.springframework.stereotype.Service;
import com.coe.approval_system.dto.*;
import com.coe.approval_system.entity.*;
import com.coe.approval_system.enums.*;
import com.coe.approval_system.repository.*;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepo;
    private final UsuarioRepository usuarioRepo;
    private final TipoSolicitudRepository tipoRepo;
    private final HistorialRepository historialRepo;
    private final NotificacionService notificacionService;

    public Solicitud crearSolicitud(CrearSolicitudRequest request) {

        Usuario solicitante = usuarioRepo.findByUsername(request.getSolicitante())
                .orElseThrow(() -> new RuntimeException("Solicitante no existe"));

        Usuario responsable = usuarioRepo.findByUsername(request.getResponsable())
                .orElseThrow(() -> new RuntimeException("Responsable no existe"));

        TipoSolicitud tipo = tipoRepo.findByNombre(request.getTipoSolicitudNombre())
                .orElseThrow(() -> new RuntimeException("Tipo de solicitud no existe"));

        Solicitud solicitud = new Solicitud();
        solicitud.setTitulo(request.getTitulo());
        solicitud.setDescripcion(request.getDescripcion());
        solicitud.setSolicitante(solicitante);
        solicitud.setResponsable(responsable);
        solicitud.setTipoSolicitud(tipo);
        solicitud.setEstado(EstadoSolicitud.PENDIENTE);
        solicitud.setFechaCreacion(LocalDateTime.now());

        solicitudRepo.save(solicitud);

        guardarHistorial(solicitud, solicitante, AccionHistorial.CREADA, "Solicitud creada");

        // 🔔 NOTIFICACIÓN SIMULADA
        notificacionService.notificar(
                responsable,
                "Tienes una nueva solicitud pendiente: " + solicitud.getTitulo());

        return solicitud;
    }

    public void aprobar(UUID id, AccionSolicitudRequest request) {
        procesar(id, request, EstadoSolicitud.APROBADO, AccionHistorial.APROBADA);
    }

    public void rechazar(UUID id, AccionSolicitudRequest request) {
        if (request.getComentario() == null || request.getComentario().isBlank()) {
            throw new RuntimeException("Comentario obligatorio al rechazar");
        }
        procesar(id, request, EstadoSolicitud.RECHAZADO, AccionHistorial.RECHAZADA);
    }

    private void procesar(UUID id, AccionSolicitudRequest request,
            EstadoSolicitud nuevoEstado, AccionHistorial accion) {

        Solicitud solicitud = solicitudRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        if (solicitud.getEstado() != EstadoSolicitud.PENDIENTE) {
            throw new RuntimeException("Solicitud ya procesada");
        }

        Usuario usuario = usuarioRepo.findByUsername(request.getUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no existe"));

        if (!usuario.getId().equals(solicitud.getResponsable().getId())) {
            throw new RuntimeException("No autorizado");
        }

        solicitud.setEstado(nuevoEstado);
        solicitudRepo.save(solicitud);

        guardarHistorial(solicitud, usuario, accion, request.getComentario());
    }

    private void guardarHistorial(Solicitud s, Usuario u,
            AccionHistorial accion, String comentario) {

        HistorialSolicitud h = new HistorialSolicitud();
        h.setSolicitud(s);
        h.setUsuario(u);
        h.setAccion(accion);
        h.setComentario(comentario);
        h.setFechaHora(LocalDateTime.now());

        historialRepo.save(h);
    }

    /*
     * ============================
     * VER DETALLE DE SOLICITUD
     * ============================
     */
    public SolicitudDetalleResponse obtenerDetalle(UUID id) {

        Solicitud solicitud = solicitudRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        List<HistorialSolicitud> historial = historialRepo.findBySolicitudIdOrderByFechaHoraAsc(id);

        SolicitudDetalleResponse response = new SolicitudDetalleResponse();
        response.setId(solicitud.getId());
        response.setTitulo(solicitud.getTitulo());
        response.setDescripcion(solicitud.getDescripcion());
        response.setEstado(solicitud.getEstado());
        response.setFechaCreacion(solicitud.getFechaCreacion());
        response.setSolicitante(solicitud.getSolicitante().getUsername());
        response.setResponsable(solicitud.getResponsable().getUsername());
        response.setTipoSolicitud(solicitud.getTipoSolicitud().getNombre());

        List<HistorialResponse> historialDTO = historial.stream().map(h -> {
            HistorialResponse dto = new HistorialResponse();
            dto.setFechaHora(h.getFechaHora());
            dto.setAccion(h.getAccion().name());
            dto.setUsuario(h.getUsuario().getUsername());
            dto.setComentario(h.getComentario());
            return dto;
        }).toList();

        response.setHistorial(historialDTO);

        return response;
    }

    /*
     * ============================
     * 🔹 NUEVO: LISTAR PENDIENTES DEL APROBADOR
     * ============================
     */
    public List<SolicitudPendienteResponse> pendientesPorResponsable(String username) {

        List<Solicitud> solicitudes = solicitudRepo.findByResponsableUsernameAndEstado(
                username, EstadoSolicitud.PENDIENTE);

        return solicitudes.stream().map(s -> {
            SolicitudPendienteResponse dto = new SolicitudPendienteResponse();
            dto.setId(s.getId());
            dto.setTitulo(s.getTitulo());
            dto.setSolicitante(s.getSolicitante().getUsername());
            dto.setTipoSolicitud(s.getTipoSolicitud().getNombre());
            dto.setFechaCreacion(s.getFechaCreacion());
            return dto;
        }).toList();
    }

    public List<SolicitudDetalleResponse> listarTodas() {
        List<Solicitud> solicitudes = solicitudRepo.findAll();

        return solicitudes.stream().map(s -> {
            SolicitudDetalleResponse response = new SolicitudDetalleResponse();
            response.setId(s.getId());
            response.setTitulo(s.getTitulo());
            response.setDescripcion(s.getDescripcion());
            response.setEstado(s.getEstado());
            response.setFechaCreacion(s.getFechaCreacion());
            response.setSolicitante(s.getSolicitante().getUsername());
            response.setResponsable(s.getResponsable().getUsername());
            response.setTipoSolicitud(s.getTipoSolicitud().getNombre());

            List<HistorialResponse> historialDTO = historialRepo.findBySolicitudIdOrderByFechaHoraAsc(s.getId())
                    .stream().map(h -> {
                        HistorialResponse dto = new HistorialResponse();
                        dto.setFechaHora(h.getFechaHora());
                        dto.setAccion(h.getAccion().name());
                        dto.setUsuario(h.getUsuario().getUsername());
                        dto.setComentario(h.getComentario());
                        return dto;
                    }).toList();

            response.setHistorial(historialDTO);

            return response;
        }).toList();
    }
}
