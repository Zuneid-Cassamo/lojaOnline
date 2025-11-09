package com.api.lojaOnline.model;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "compra")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CompraModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao = LocalDateTime.now();

    // 🔗 Uma compra está associada a um único pedido
    @OneToOne
    @JoinColumn(name = "id_pedido", nullable = false)
    private PedidoModel pedido;

    // 🔗 Uma compra pode ter um pagamento (relação 1:1)
    @OneToOne(mappedBy = "compra", cascade = CascadeType.ALL)
    private PagamentoModel pagamento;
}