package com.api.lojaOnline.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "carrinho")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CarrinhoModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @OneToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    @JsonBackReference
    private ClienteModel cliente;

    @OneToMany(mappedBy = "carrinho", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<ItemCarrinhoModel> itensCarrinho = new ArrayList<>();

    // Adiciona um item ao carrinho
    public void adicionarItem(ItemCarrinhoModel item) {
        itensCarrinho.add(item);
        item.setCarrinho(this);
    }
   
    // Método auxiliar — calcula o valor total do carrinho
    @Transient
    @JsonProperty("valorTotal")
    public Double calcularTotal() {
        if (itensCarrinho == null || itensCarrinho.isEmpty()) {
            return 0.0;
        }
        return itensCarrinho.stream()
                .mapToDouble(ItemCarrinhoModel::calcularSubtotal)
                .sum();
    }

}
