package com.github.mewesmee.requisicoes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.mewesmee.requisicoes.model.Loja;


public interface LojaRepository extends JpaRepository<Loja, Long> {
    
}