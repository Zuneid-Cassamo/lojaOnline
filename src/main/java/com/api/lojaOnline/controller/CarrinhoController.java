package com.api.lojaOnline.controller;

import com.api.lojaOnline.model.CarrinhoModel;
import com.api.lojaOnline.model.ItemCarrinhoModel;
import com.api.lojaOnline.service.CarrinhoService;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lojaOnline/carrinho")
public class CarrinhoController {

    private final CarrinhoService carrinhoService;

    public CarrinhoController(CarrinhoService carrinhoService) {
        this.carrinhoService = carrinhoService;
    }

    //  Buscar carrinho de um cliente
    @GetMapping("/{clienteId}")
    public ResponseEntity<CarrinhoModel> findCarrinho(@PathVariable Long clienteId) {
        CarrinhoModel carrinho = carrinhoService.findCarrinho(clienteId);
        return ResponseEntity.ok(carrinho);
    }

    // FindALL
    @GetMapping()
    public ResponseEntity<List<CarrinhoModel>> findAll() {
        return ResponseEntity.ok(carrinhoService.findAll());
    }

    //  Adicionar item ao carrinho
    @PostMapping("/{clienteId}/adicionar")
    public ResponseEntity<?> adicionarItem(
            @PathVariable Long clienteId,
            @RequestBody ItemCarrinhoModel item) {

        Map<String, Object> result = carrinhoService.adicionarItem(clienteId, item);
        boolean existed = Boolean.TRUE.equals(result.get("existed"));
        CarrinhoModel carrinho = (CarrinhoModel) result.get("carrinho");

        if (existed) {
            
            return ResponseEntity.ok(Map.of(
                "message","Produto já existe — quantidade incrementada +1",
                "carrinho", carrinho
            ));
        } else {
            return ResponseEntity.ok(Map.of(
                "message","Item adicionado ao carrinho",
                "carrinho", carrinho
            ));
        }
    }


    // Remover item do carrinho
    @DeleteMapping("/{clienteId}/remover/{produtoId}")
    public ResponseEntity<CarrinhoModel> removerItem(
            @PathVariable Long clienteId,
            @PathVariable Long produtoId) {

        CarrinhoModel carrinho = carrinhoService.removerProduto(clienteId, produtoId);
        return ResponseEntity.ok(carrinho);
    }

    /* Corrigir Bug de Atualizar quantidade de um Produto Manualmente
    // Atualizar quantidade de um item
    @PutMapping("/{clienteId}/atualizar/{produtoId}/quantidade")
    public ResponseEntity<CarrinhoModel> atualizarQuantidade(
            @PathVariable Long clienteId,
            @PathVariable Long produtoId,
            @RequestParam int quantidade) {

        CarrinhoModel carrinho = carrinhoService.atualizarQuantidade(clienteId, produtoId, quantidade);
        return ResponseEntity.ok(carrinho);
    }
    */

    // 🔹 Limpar carrinho inteiro
    @DeleteMapping("/{clienteId}/limpar")
    public ResponseEntity<CarrinhoModel> limparCarrinho(@PathVariable Long clienteId) {
        CarrinhoModel carrinho = carrinhoService.limparCarrinho(clienteId);
        return ResponseEntity.ok(carrinho);
    }
}
