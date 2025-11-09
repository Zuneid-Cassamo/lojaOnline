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
@RequestMapping("/cliente")
public class ClienteController {
    
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // add
    @PostMapping
    public ClienteModel add(@RequestBody ClienteModel clienteModel) {
        return clienteService.add(clienteModel);
    }

    // list
    @GetMapping
    public List<ClienteModel> listAll() {
        return clienteService.listAll();
    }

    // list by Id
    @GetMapping("/{id}")
    public ClienteModel listById(@PathVariable Long id) {
        return clienteService.listById(id);
    }

    // deletar
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clienteService.delete(id);
    }
}
