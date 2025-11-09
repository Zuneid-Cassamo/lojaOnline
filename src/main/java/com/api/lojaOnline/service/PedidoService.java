package com.api.lojaOnline.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.lojaOnline.model.CarrinhoModel;
import com.api.lojaOnline.model.ClienteModel;
import com.api.lojaOnline.model.CompraModel;
import com.api.lojaOnline.model.ItemCarrinhoModel;
import com.api.lojaOnline.model.ItemPedidoModel;
import com.api.lojaOnline.model.PedidoModel;
import com.api.lojaOnline.repository.CarrinhoRepository;
import com.api.lojaOnline.repository.CompraRepository;
import com.api.lojaOnline.repository.PedidoRepository;
import com.api.lojaOnline.repository.ClienteRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final CompraRepository compraRepository;
    private final CarrinhoRepository carrinhoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         CompraRepository compraRepository,
                         CarrinhoRepository carrinhoRepository,
                         ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.compraRepository = compraRepository;
        this.carrinhoRepository = carrinhoRepository;
        this.clienteRepository = clienteRepository;
    }

    /**
     * Cria um Pedido a partir do carrinho do cliente (checkout).
     * Converte ItemCarrinho -> ItemPedido, grava precoUnitario, persiste Pedido e Compra, e limpa o carrinho.
     */
    @Transactional
    public PedidoModel criarPedidoAPartirDoCarrinho(Long clienteId) {
        ClienteModel cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        CarrinhoModel carrinho = cliente.getCarrinho();
        if (carrinho == null) {
            carrinho = carrinhoRepository.findByCliente(cliente)
                    .orElseThrow(() -> new EntityNotFoundException("Carrinho não encontrado para o cliente"));
        }

        List<ItemCarrinhoModel> itensCarrinho = carrinho.getItensCarrinho();
        if (itensCarrinho == null || itensCarrinho.isEmpty()) {
            throw new IllegalStateException("Carrinho vazio. Não é possível criar pedido.");
        }

        // cria pedido
        PedidoModel pedido = new PedidoModel();
        pedido.setCliente(cliente);
        pedido.setDataCriacao(LocalDateTime.now());
        pedido.setStatus(false); // pendente

        // converte itens do carrinho para itens do pedido
        for (ItemCarrinhoModel itemCarrinho : itensCarrinho) {
            ItemPedidoModel itemPedido = new ItemPedidoModel();
            itemPedido.setProduto(itemCarrinho.getProduto());
            itemPedido.setQuantidade(itemCarrinho.getQuantidade());
            itemPedido.setPrecoUnitario(itemCarrinho.getProduto().getPreco());

            pedido.adicionarItem(itemPedido);
        }

        // salva pedido (cascade salva itens)
        PedidoModel pedidoSalvo = pedidoRepository.save(pedido);

        // cria compra associada ao pedido
        CompraModel compra = new CompraModel();
        compra.setPedido(pedidoSalvo);
        compra.setDataCriacao(LocalDateTime.now());
        compraRepository.save(compra);

        // limpa carrinho
        carrinho.getItensCarrinho().clear();
        carrinhoRepository.save(carrinho);

        return pedidoSalvo;
    }

    public PedidoModel buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado"));
    }

    public List<PedidoModel> buscarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }
}

