package com.api.lojaOnline.model;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pedido")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PedidoModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Muitos pedidos podem pertencer a um cliente
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private ClienteModel cliente;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao = LocalDateTime.now();

    private Boolean status;

    // 🔗 Um pedido possui vários itens
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ItemPedidoModel> itensPedido;

    // Adiciona um item ao carrinho
    public void adicionarItem(ItemPedidoModel item) {
        itensPedido.add(item);
        item.setPedido(this);
    }

    // Método auxiliar — calcula o valor total do carrinho
    @Transient
    @JsonProperty("valorTotal")
    public Double calcularTotal() {
        if (itensPedido == null || itensPedido.isEmpty()) {
            return 0.0;
        }
        return itensPedido.stream()
                .mapToDouble(ItemPedidoModel::calcularSubtotal)
                .sum();
    }
}
