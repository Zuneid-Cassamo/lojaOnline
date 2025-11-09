package com.api.lojaOnline.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.lojaOnline.model.AdministradorModel;
import com.api.lojaOnline.service.AdministradorService;

@RestController
@RequestMapping("/admin")
public class AdministradorController {

    private final AdministradorService administradorService;

    public AdministradorController(AdministradorService administradorService) {
        this.administradorService = administradorService;
    }
    // add
    @PostMapping
    public AdministradorModel add(@RequestBody AdministradorModel administradorModel) {
        return administradorService.add(administradorModel);
    }

    // list
    @GetMapping
    public List<AdministradorModel> listAll() {
        return administradorService.listAll();
    }

    // list by Id
    @GetMapping("/{id}")
    public AdministradorModel listById(@PathVariable Long id) {
        return administradorService.listById(id);
    }

    // deletar
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        administradorService.delete(id);
    }
}
