package com.api.lojaOnline.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.lojaOnline.model.PagamentoModel;
import com.api.lojaOnline.service.PagamentoService;

@RestController
@RequestMapping("/lojaOnline/pagamentos")
public class PagamentoController {

    @Autowired
    private PagamentoService pagamentoService;

    // 🔹 Simular pagamento
    @PostMapping("/processar")
    public ResponseEntity<PagamentoModel> processarPagamento(
            @RequestParam Long compraId,
            @RequestParam String metodo) {

        PagamentoModel pagamento = pagamentoService.processarPagamento(compraId, metodo);
        return ResponseEntity.ok(pagamento);
    }

    // 🔹 Buscar pagamento por ID
    @GetMapping("/{id}")
    public ResponseEntity<PagamentoModel> buscarPagamento(@PathVariable Long id) {
        PagamentoModel pagamento = pagamentoService.buscarPagamentoPorId(id);
        return ResponseEntity.ok(pagamento);
    }

    // 🔹 Atualizar status manualmente
    @PutMapping("/{id}/status")
    public ResponseEntity<PagamentoModel> atualizarStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        PagamentoModel pagamentoAtualizado = pagamentoService.atualizarStatus(id, status);
        return ResponseEntity.ok(pagamentoAtualizado);
    }
}