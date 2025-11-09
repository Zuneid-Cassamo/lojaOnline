package com.api.lojaOnline.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.api.lojaOnline.model.ProdutoModel;
import com.api.lojaOnline.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;

    // Adicionar Produto
    public ProdutoModel add(ProdutoModel produto) {
        return produtoRepository.save(produto);
    }

    // Listar todos produtos
    public List<ProdutoModel> listAll() {
        return produtoRepository.findAll();
    }

    // Listar por ID
    public Optional<ProdutoModel> listById(Long id) {
        return produtoRepository.findById(id);
    }

    // Deletar
    public void delete(Long id) {
        produtoRepository.deleteById(id);
    }
}
