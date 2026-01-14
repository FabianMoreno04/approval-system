package com.coe.approval_system.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.coe.approval_system.entity.Notificacion;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {

    List<Notificacion> findByUsuarioUsernameAndLeidaFalse(String username);
}
