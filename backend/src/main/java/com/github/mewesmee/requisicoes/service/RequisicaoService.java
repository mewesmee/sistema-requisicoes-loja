package com.github.mewesmee.requisicoes.service;

import com.github.mewesmee.requisicoes.model.Piso;
import com.github.mewesmee.requisicoes.model.Requisicao;
import com.github.mewesmee.requisicoes.model.StatusRequisicao;
import com.github.mewesmee.requisicoes.repository.PisoRepository;
import com.github.mewesmee.requisicoes.repository.RequisicaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RequisicaoService {

    private final RequisicaoRepository requisicaoRepository;
    private final PisoRepository pisoRepository;

    public RequisicaoService(
            RequisicaoRepository requisicaoRepository,
            PisoRepository pisoRepository) {
        this.requisicaoRepository = requisicaoRepository;
        this.pisoRepository = pisoRepository;
    }

    public List<Requisicao> listarPorPiso(Long pisoId) {
        return requisicaoRepository.findByPisoId(pisoId);
    }

    public Requisicao buscarPorId(Long id) {
        return requisicaoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Requisição não encontrada"));

    }

    public Requisicao criar(Long pisoId) {

        Piso piso = pisoRepository.findById(pisoId)
                .orElseThrow(() ->
                        new RuntimeException("Piso não encontrado"));

        boolean requisicaoAtiva =
                requisicaoRepository.existsByPisoIdAndStatusRequisicaoNot(
                        pisoId,
                        StatusRequisicao.FINALIZADA
                );

        if (requisicaoAtiva) {
            throw new RuntimeException(
                    "Este piso já possui uma requisição ativa"
            );
        }

        Requisicao requisicao = new Requisicao();

        requisicao.setPiso(piso);
        requisicao.setStatusRequisicao(StatusRequisicao.EM_ANDAMENTO);
        requisicao.setDataCriacao(LocalDateTime.now());

        return requisicaoRepository.save(requisicao);
    }

    public Requisicao iniciarSeparacao(Long requisicaoId) {

        Requisicao requisicao = buscarPorId(requisicaoId);

        if (requisicao.getStatusRequisicao() != StatusRequisicao.EM_ANDAMENTO) {
            throw new RuntimeException(
                "Esta requisição não pode iniciar a separação");
        }

        requisicao.setStatusRequisicao(StatusRequisicao.EM_SEPARACAO);

        return requisicaoRepository.save(requisicao);
    }

    public Requisicao finalizar(Long requisicaoId) {

        Requisicao requisicao = buscarPorId(requisicaoId);

        if (requisicao.getStatusRequisicao() != StatusRequisicao.EM_ANDAMENTO) {
            throw new RuntimeException(
                "Esta requisição não pode ser finalizada");
        }

        requisicao.setStatusRequisicao(StatusRequisicao.FINALIZADA);
        requisicao.setDataFinalizacao(LocalDateTime.now());

        return requisicaoRepository.save(requisicao);
    }
}
