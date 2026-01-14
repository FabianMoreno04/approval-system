package com.coe.approval_system.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.coe.approval_system.entity.TipoSolicitud;

public interface TipoSolicitudRepository extends JpaRepository<TipoSolicitud, Long> {
    Optional<TipoSolicitud> findByNombre(String nombre);
}
