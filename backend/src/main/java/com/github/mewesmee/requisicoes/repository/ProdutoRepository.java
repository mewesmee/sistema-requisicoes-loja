package com.github.mewesmee.requisicoes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.mewesmee.requisicoes.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
    
    List<Produto> findByLojaId(Long lojaId);

    boolean existsByCodigoAndLojaId(String codigo, Long lojaId);
}
