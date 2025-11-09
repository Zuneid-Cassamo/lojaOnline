package com.api.lojaOnline.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.lojaOnline.controller.request.ProdutoRequest;
import com.api.lojaOnline.controller.response.ProdutoResponse;
import com.api.lojaOnline.mapper.ProdutoMapper;
import com.api.lojaOnline.model.ProdutoModel;
import com.api.lojaOnline.service.ProdutoService;

@RestController
@RequestMapping("/lojaOnline/produto")
public class ProdutoController {
    
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ProdutoResponse> add(@RequestBody ProdutoRequest produto) {
        ProdutoModel newProduto = ProdutoMapper.toProduto(produto);
        ProdutoModel savedProduto = produtoService.add(newProduto);
        ProdutoResponse produtoResponse = ProdutoMapper.toProdutoResponse(savedProduto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoResponse);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> listAll() {
        List<ProdutoResponse> produto = produtoService.listAll()
                                .stream()
                                .map(ProdutoMapper::toProdutoResponse)
                                .toList();

        return ResponseEntity.ok(produto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> listById(@PathVariable Long id) {
        return produtoService.listById(id)
            .map(produto -> ResponseEntity.ok(ProdutoMapper.toProdutoResponse(produto)))
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produtoService.delete(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}