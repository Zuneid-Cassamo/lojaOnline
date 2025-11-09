package com.api.lojaOnline.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.lojaOnline.model.CompraModel;
import com.api.lojaOnline.model.PagamentoModel;
import com.api.lojaOnline.repository.CompraRepository;
import com.api.lojaOnline.repository.PagamentoRepository;

@Service
public class PagamentoService {

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Autowired
    private CompraRepository compraRepository;

    // Simula o processamento do pagamento
    public PagamentoModel processarPagamento(Long compraId, String metodo) {
        Optional<CompraModel> compraOpt = compraRepository.findById(compraId);

        if (compraOpt.isEmpty()) {
            throw new RuntimeException("Compra não encontrada com o ID: " + compraId);
        }

        CompraModel compra = compraOpt.get();

        PagamentoModel pagamento = new PagamentoModel();
        pagamento.setCompra(compra);
        pagamento.setValor(compra.getPedido().calcularTotal());
        pagamento.setMetodo(metodo);
        pagamento.setDataTransacao(LocalDateTime.now());

        // Simulação do resultado do pagamento
        if (metodo.equalsIgnoreCase("M-Pesa")) {
            pagamento.setStatus("APROVADO");
        } else {
            pagamento.setStatus("PENDENTE");
        }

        return pagamentoRepository.save(pagamento);
    }

    public PagamentoModel buscarPagamentoPorId(Long id) {
        return pagamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado com ID: " + id));
    }

    public PagamentoModel atualizarStatus(Long id, String novoStatus) {
        PagamentoModel pagamento = buscarPagamentoPorId(id);
        pagamento.setStatus(novoStatus);
        return pagamentoRepository.save(pagamento);
    }
}
