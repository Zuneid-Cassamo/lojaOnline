package com.api.lojaOnline.service;

import org.springframework.stereotype.Service;

import com.api.lojaOnline.model.AdministradorModel;
import com.api.lojaOnline.model.enums.TipoUsuario;
import com.api.lojaOnline.repository.AdministradorRepository;

@Service
public class AdministradorService extends UsuarioService<AdministradorModel> {

    private final AdministradorRepository administradorRepository;

    public AdministradorService(AdministradorRepository administradorRepository) {
        super(administradorRepository);
        this.administradorRepository = administradorRepository;
    }

    @Override
    public AdministradorModel save(AdministradorModel admin) {
        admin.setTipoUsuario(TipoUsuario.ADMIN);
        return super.save(admin);
    }
}