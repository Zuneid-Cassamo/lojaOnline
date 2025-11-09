package com.api.lojaOnline.controller.response;

import lombok.Builder;

@Builder
public record ProdutoResponse(Long id,
                            String nome,
                            String descricao,
                            Double preco,
                            int estoque) {
}
