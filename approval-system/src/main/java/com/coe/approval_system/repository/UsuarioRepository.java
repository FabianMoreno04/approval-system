package com.coe.approval_system.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.coe.approval_system.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}
