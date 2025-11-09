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
@RequestMapping("/lojaOnline/admin")
public class AdministradorController {

    private final AdministradorService administradorService;

    public AdministradorController(AdministradorService administradorService) {
        this.administradorService = administradorService;
    }

    @PostMapping
    public AdministradorModel save(@RequestBody AdministradorModel administradorModel) {
        return administradorService.save(administradorModel);
    }

    @GetMapping
    public List<AdministradorModel> findAll() {
        return administradorService.findAll();
    }

    @GetMapping("/{id}")
    public AdministradorModel findById(@PathVariable Long id) {
        return administradorService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        administradorService.delete(id);
    }
}
