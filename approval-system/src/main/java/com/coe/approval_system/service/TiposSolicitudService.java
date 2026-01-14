package com.coe.approval_system.service;

import com.coe.approval_system.entity.TipoSolicitud;
import com.coe.approval_system.repository.TipoSolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TiposSolicitudService {

    private final TipoSolicitudRepository tipoSolicitudRepo;

    public List<TipoSolicitud> listarTiposSolicitud() {
        return tipoSolicitudRepo.findAll();
    }

}
