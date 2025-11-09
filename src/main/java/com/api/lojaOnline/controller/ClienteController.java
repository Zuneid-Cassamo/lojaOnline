package com.api.lojaOnline.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.lojaOnline.model.ClienteModel;
import com.api.lojaOnline.service.ClienteService;

@RestController
@RequestMapping("/lojaOnline/cliente")
public class ClienteController {
    
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // add
    @PostMapping
    public ClienteModel save(@RequestBody ClienteModel clienteModel) {
        return clienteService.save(clienteModel);
    }

    // list
    @GetMapping
    public List<ClienteModel> findAll() {
        return clienteService.findAll();
    }

    // list by Id
    @GetMapping("/{id}")
    public ClienteModel findById(@PathVariable Long id) {
        return clienteService.findById(id);
    }

    // deletar
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clienteService.delete(id);
    }
}
