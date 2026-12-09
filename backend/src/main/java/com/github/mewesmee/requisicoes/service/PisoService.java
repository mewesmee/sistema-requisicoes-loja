package com.github.mewesmee.requisicoes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.mewesmee.requisicoes.model.Piso;
import com.github.mewesmee.requisicoes.repository.PisoRepository;

@Service
public class PisoService {

    private final PisoRepository pisoRepository;

    public PisoService(PisoRepository pisoRepository) {
        this.pisoRepository = pisoRepository;
    }

    public List<Piso> listarTodos() {
        return pisoRepository.findAll();
    }

    public List<Piso> listarPorLoja(Long lojaId) {
        return pisoRepository.findByLojaId(lojaId);
    }

    public Piso buscarPorId(Long id) {
        return pisoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Piso não encontrado"));
    }

    public Piso salvar(Piso piso) {
        return pisoRepository.save(piso);
    }
}