package com.api.lojaOnline.service;

import org.springframework.stereotype.Service;

import com.api.lojaOnline.model.CarrinhoModel;
import com.api.lojaOnline.model.ClienteModel;
import com.api.lojaOnline.model.enums.TipoUsuario;
import com.api.lojaOnline.repository.CarrinhoRepository;
import com.api.lojaOnline.repository.ClienteRepository;

@Service
public class ClienteService extends UsuarioService<ClienteModel>{

    private final ClienteRepository clienteRepository;
    private final CarrinhoRepository carrinhoRepository;

    public ClienteService(ClienteRepository clienteRepository, CarrinhoRepository carrinhoRepository) {
        super(clienteRepository);
        this.clienteRepository = clienteRepository;
        this.carrinhoRepository = carrinhoRepository;
    }

    @Override
    public ClienteModel save(ClienteModel cliente) {
        cliente.setTipoUsuario(TipoUsuario.CLIENTE);
        // Salva o cliente PELA PRIMEIRA VEZ (a senha deve ser criptografada aqui ou em super.add)
        ClienteModel novoClienteSalvo = super.save(cliente); 
        // 2. Lógica Específica do Cliente (Criação do Carrinho)
        CarrinhoModel carrinho = new CarrinhoModel();
        // O cliente deve ser o que acabou de ser salvo, para garantir que tem o ID.
        carrinho.setCliente(novoClienteSalvo); 
        
        CarrinhoModel carrinhoSalvo = carrinhoRepository.save(carrinho);
        // 3. Atualizar o cliente com o carrinho criado
        novoClienteSalvo.setCarrinho(carrinhoSalvo);
        // Retorna o cliente (o relacionamento @OneToOne pode já ter sido atualizado 
        // pela cascade ou pelo retorno do save)
        return novoClienteSalvo;
    }

}