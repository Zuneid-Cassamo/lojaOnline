package com.api.lojaOnline.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.lojaOnline.model.ProdutoModel;
import com.api.lojaOnline.service.ProdutoService;

@RestController
@RequestMapping("/lojaOnline/produto")
public class ProdutoController {
    
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Adicionar Produto
    @PostMapping
    public ProdutoModel add(@RequestBody ProdutoModel produto) {
        return produtoService.add(produto);
    }

    // Listar todos produtos
    @GetMapping
    public List<ProdutoModel> listAll() {
        return produtoService.listAll();
    }

    // Listar por ID
    @GetMapping("/{id}")
    public ProdutoModel listById(@PathVariable Long id) {
        return produtoService.listById(id);
    }

    // Deletar
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        produtoService.delete(id);
    }
}