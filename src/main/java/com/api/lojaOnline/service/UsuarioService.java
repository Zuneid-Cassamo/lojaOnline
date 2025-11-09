package com.api.lojaOnline.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.lojaOnline.model.UsuarioModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class UsuarioService<T extends UsuarioModel> {
    private final JpaRepository<T, Long> repository;

    public T save(T usuario) {
        return repository.save(usuario);
    }

    public List<T> findAll() {
        return repository.findAll();
    }

    public T findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}