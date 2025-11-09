package com.api.lojaOnline.controller.request;

import lombok.Builder;

@Builder
public record ProdutoRequest(String nome,
                            String descricao,
                            Double preco,
                            int estoque) {
    
}