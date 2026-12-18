package com.github.mewesmee.requisicoes.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.mewesmee.requisicoes.model.ItemRequisicao;

public interface ItemRequisicaoRepository extends JpaRepository<ItemRequisicao, Long>{
    
    List<ItemRequisicao> findByRequisicaoId(Long requisicaoId);

    Optional<ItemRequisicao> findByRequisicaoIdAndProdutoId(
        Long requisicaoId,
        Long produtoId
    );
}
