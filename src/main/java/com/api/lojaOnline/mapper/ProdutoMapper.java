package com.api.lojaOnline.mapper;

import com.api.lojaOnline.controller.request.ProdutoRequest;
import com.api.lojaOnline.controller.response.ProdutoResponse;
import com.api.lojaOnline.model.ProdutoModel;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ProdutoMapper {

    public static ProdutoModel toProduto(ProdutoRequest request) {
        return ProdutoModel
            .builder()
            .nome(request.nome())
            .descricao(request.descricao())
            .preco(request.preco())
            .estoque(request.estoque())
            .build();
    }

    public static ProdutoResponse toProdutoResponse(ProdutoModel produto) {
        return ProdutoResponse
            .builder()
            .id(produto.getId())
            .nome(produto.getNome())
            .descricao(produto.getDescricao())
            .preco(produto.getPreco())
            .estoque(produto.getEstoque())
            .build();
    }
    
}
