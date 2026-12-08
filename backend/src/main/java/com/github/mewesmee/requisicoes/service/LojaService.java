package com.github.mewesmee.requisicoes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.mewesmee.requisicoes.model.Loja;
import com.github.mewesmee.requisicoes.repository.LojaRepository;

@Service
public class LojaService {

    private final LojaRepository lojaRepository;

    public LojaService(LojaRepository lojaRepository) {
        this.lojaRepository = lojaRepository;
    }

    public List<Loja> listarTodas() {
        return lojaRepository.findAll();
    }

    public Loja buscarPorId(Long id) {
        return lojaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Loja não encontrada"));
        }
    
    public Loja salvar(Loja loja) {
        return lojaRepository.save(loja);
    }
}