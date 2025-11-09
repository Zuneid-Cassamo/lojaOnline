package com.api.lojaOnline.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.lojaOnline.model.AdministradorModel;

@Repository
public interface AdministradorRepository extends JpaRepository<AdministradorModel, Long> {
    
}
