package com.coe.approval_system.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.coe.approval_system.entity.Usuario;
import com.coe.approval_system.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
