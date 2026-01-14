package com.coe.approval_system.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import com.coe.approval_system.entity.HistorialSolicitud;

public interface HistorialRepository extends JpaRepository<HistorialSolicitud, Long> {
    List<HistorialSolicitud> findBySolicitudIdOrderByFechaHoraAsc(UUID solicitudId);
}
