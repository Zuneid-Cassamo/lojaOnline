package com.api.lojaOnline.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.lojaOnline.model.CarrinhoModel;
import com.api.lojaOnline.model.ClienteModel;

@Repository
public interface CarrinhoRepository extends JpaRepository<CarrinhoModel, Long> {
    
    // 🔹 Busca o carrinho associado a um cliente específico
    Optional<CarrinhoModel> findByCliente(ClienteModel cliente);
    
}
