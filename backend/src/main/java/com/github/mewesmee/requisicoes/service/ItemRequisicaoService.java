package com.github.mewesmee.requisicoes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.mewesmee.requisicoes.model.ItemRequisicao;
import com.github.mewesmee.requisicoes.repository.ItemRequisicaoRepository;

@Service
public class ItemRequisicaoService {

    private final ItemRequisicaoRepository itemRequisicaoRepository;
    
     public ItemRequisicaoService(
            ItemRequisicaoRepository itemRequisicaoRepository) {
        this.itemRequisicaoRepository = itemRequisicaoRepository;
    }

    public List<ItemRequisicao> listarPorRequisicao(Long requisicaoId) {
        return itemRequisicaoRepository.findByRequisicaoId(requisicaoId);
    }

    public ItemRequisicao buscarPorId(Long id) {
        return itemRequisicaoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Item da requisição não encontrado"));
    }
}
