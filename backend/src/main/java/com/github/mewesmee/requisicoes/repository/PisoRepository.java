package com.github.mewesmee.requisicoes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.mewesmee.requisicoes.model.Piso;

public interface PisoRepository extends JpaRepository<Piso, Long> {
    
    List<Piso> findByLojaId(Long lojaId);
}