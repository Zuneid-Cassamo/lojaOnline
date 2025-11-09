package com.api.lojaOnline.controller;

import com.api.lojaOnline.model.PedidoModel;
import com.api.lojaOnline.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lojaOnline/pedido")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Checkout: cria pedido a partir do carrinho do cliente
    @PostMapping("/checkout/{clienteId}")
    public ResponseEntity<PedidoModel> checkout(@PathVariable Long clienteId) {
        PedidoModel pedido = pedidoService.criarPedidoAPartirDoCarrinho(clienteId);
        return ResponseEntity.ok(pedido);
    }

    // Buscar pedido por id
    @GetMapping("/{id}")
    public ResponseEntity<PedidoModel> getPedido(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    // Listar pedidos de um cliente
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PedidoModel>> getPedidosDoCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(pedidoService.buscarPorCliente(clienteId));
    }
}
