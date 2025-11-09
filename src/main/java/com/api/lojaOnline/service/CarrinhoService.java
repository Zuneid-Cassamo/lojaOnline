package com.api.lojaOnline.service;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.lojaOnline.model.CarrinhoModel;
import com.api.lojaOnline.model.ClienteModel;
import com.api.lojaOnline.model.ItemCarrinhoModel;
import com.api.lojaOnline.model.ProdutoModel;
import com.api.lojaOnline.repository.CarrinhoRepository;
import com.api.lojaOnline.repository.ClienteRepository;
import com.api.lojaOnline.repository.ProdutoRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CarrinhoService {

    private final CarrinhoRepository carrinhoRepository;
    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;

    public CarrinhoService(CarrinhoRepository carrinhoRepository,
                           ProdutoRepository produtoRepository,
                           ClienteRepository clienteRepository) {
        this.carrinhoRepository = carrinhoRepository;
        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
    }

    // 🔹 Obter carrinho de um cliente (cria um novo se não existir)
    public CarrinhoModel findCarrinho(Long clienteId) {
        ClienteModel cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        return carrinhoRepository.findByCliente(cliente)
                .orElseGet(() -> {
                    CarrinhoModel novoCarrinho = new CarrinhoModel();
                    novoCarrinho.setCliente(cliente);
                    return carrinhoRepository.save(novoCarrinho);
                });
    }

    // Listar todos os carrinhos
    public List<CarrinhoModel> findAll() {
        return carrinhoRepository.findAll();
    }

    //  Adicionar produto ao carrinho, Adicionar item ao carrinho
    @Transactional
    public Map<String, Object> adicionarItem(Long clienteId, ItemCarrinhoModel itemRecebido) {
        if (itemRecebido == null || itemRecebido.getProduto() == null
                || itemRecebido.getProduto().getId() == null) {
            throw new IllegalArgumentException("Envie 'produto.id' no corpo do item.");
        }

        CarrinhoModel carrinho = findCarrinho(clienteId);

        Long produtoId = itemRecebido.getProduto().getId();
        ProdutoModel produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        // quantidade adicionada sempre 1 na ação de "adicionar"
        int quantidadeParaAdicionar = 1;

        Optional<ItemCarrinhoModel> existente = carrinho.getItensCarrinho().stream()
                .filter(it -> it.getProduto() != null && produtoId.equals(it.getProduto().getId()))
                .findFirst();

        boolean existed = false;

        if (existente.isPresent()) {
            ItemCarrinhoModel item = existente.get();
            item.setQuantidade(item.getQuantidade() + quantidadeParaAdicionar);
            item.calcularSubtotal();
            existed = true;
        } else {
            ItemCarrinhoModel novo = new ItemCarrinhoModel();
            novo.setProduto(produto);             // produto do BD
            novo.setQuantidade(quantidadeParaAdicionar); // força 1
            novo.setCarrinho(carrinho);           // vincula ao carrinho
            // usa o helper do CarrinhoModel
            carrinho.adicionarItem(novo);
        }

        CarrinhoModel salvo = carrinhoRepository.save(carrinho);

        Map<String, Object> resp = new HashMap<>();
        resp.put("existed", existed);
        resp.put("carrinho", salvo);
        return resp;
    }


    //  Remover produto do carrinho
    @Transactional
    public CarrinhoModel removerProduto(Long clienteId, Long produtoId) {
        CarrinhoModel carrinho = findCarrinho(clienteId);

        carrinho.getItensCarrinho().removeIf(
                item -> item.getProduto().getId().equals(produtoId)
        );

        //carrinho.setValorTotal(carrinho.calcularTotal());
        return carrinhoRepository.save(carrinho);
    }

    /* Corrigir Bug de Atualizar quantidade de um Produto Manualmente
    //  Atualizar quantidade de um produto
    public CarrinhoModel atualizarQuantidade(Long clienteId, Long produtoId, int novaQuantidade) {
        CarrinhoModel carrinho = findCarrinho(clienteId);

        carrinho.getItensCarrinho().forEach(item -> {
            if (item.getProduto().getId().equals(produtoId)) {
                item.calcularSubtotal();
                item.setQuantidade(novaQuantidade);
            }
        });
    
        carrinho.calcularTotal();
        return carrinhoRepository.save(carrinho);
    }
    */

    // Limpar carrinho
    @Transactional
    public CarrinhoModel limparCarrinho(Long clienteId) {
        CarrinhoModel carrinho = findCarrinho(clienteId);
        carrinho.getItensCarrinho().clear();
        //carrinho.setValorTotal(0.0);
        return carrinhoRepository.save(carrinho);
    }
}
