package com.github.mewesmee.requisicoes.repository;

import com.github.mewesmee.requisicoes.model.Requisicao;
import com.github.mewesmee.requisicoes.model.StatusRequisicao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequisicaoRepository extends JpaRepository<Requisicao, Long> {

    List<Requisicao> findByPisoId(Long pisoId);

    boolean existsByPisoIdAndStatusRequisicaoNot(
            Long pisoId,
            StatusRequisicao statusRequisicao
    );
}
