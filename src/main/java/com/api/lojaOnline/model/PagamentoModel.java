package com.api.lojaOnline.model;

import java.time.LocalDateTime;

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
@Table(name = "pagamento")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PagamentoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double valor;

    @Column(nullable = false)
    private String metodo; // exemplo: "MPesa", "Cartão", "Paypal"

    @Column(nullable = false)
    private String status; // exemplo: "PENDENTE", "APROVADO", "CANCELADO"

    @Column(name = "data_transacao", nullable = false)
    private LocalDateTime dataTransacao = LocalDateTime.now();

    // 🔗 Relacionamento 1:1 com CompraModel
    @OneToOne
    @JoinColumn(name = "id_compra", nullable = false)
    private CompraModel compra;
}