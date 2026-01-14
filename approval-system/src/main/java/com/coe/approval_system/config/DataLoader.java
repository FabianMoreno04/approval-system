package com.coe.approval_system.config;

import com.coe.approval_system.entity.TipoSolicitud;
import com.coe.approval_system.entity.Usuario;
import com.coe.approval_system.repository.TipoSolicitudRepository;
import com.coe.approval_system.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final UsuarioRepository usuarioRepo;
    private final TipoSolicitudRepository tipoRepo;

    @Bean
    CommandLineRunner loadData() {
        return args -> {

            if (usuarioRepo.count() == 0) {
                Usuario u1 = new Usuario();
                u1.setUsername("juan");
                u1.setEmail("juan@empresa.com");

                Usuario u2 = new Usuario();
                u2.setUsername("maria");
                u2.setEmail("maria@empresa.com");

                usuarioRepo.save(u1);
                usuarioRepo.save(u2);
            }

            if (tipoRepo.count() == 0) {
                tipoRepo.save(new TipoSolicitud(null, "Despliegue", "Publicar microservicio", true));
                tipoRepo.save(new TipoSolicitud(null, "Acceso", "Acceso a herramienta", true));
                tipoRepo.save(new TipoSolicitud(null, "Cambio Técnico", "Cambios en pipeline", true));
            }

        };
    }
}
