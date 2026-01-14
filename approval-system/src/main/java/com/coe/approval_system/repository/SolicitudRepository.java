package com.coe.approval_system.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import com.coe.approval_system.entity.*;
import com.coe.approval_system.enums.EstadoSolicitud;

public interface SolicitudRepository extends JpaRepository<Solicitud, UUID> {
    List<Solicitud> findByResponsableUsernameAndEstado(String username, EstadoSolicitud estado);
}
