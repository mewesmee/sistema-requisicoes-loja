package com.github.mewesmee.requisicoes.controller;

import com.github.mewesmee.requisicoes.model.Requisicao;
import com.github.mewesmee.requisicoes.service.RequisicaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requisicoes")
public class RequisicaoController {

    private final RequisicaoService requisicaoService;

    public RequisicaoController(RequisicaoService requisicaoService) {
        this.requisicaoService = requisicaoService;
    }

    @GetMapping("/piso/{pisoId}")
    public List<Requisicao> listarPorPiso(@PathVariable Long pisoId) {
        return requisicaoService.listarPorPiso(pisoId);
    }

    @GetMapping("/{id}")
    public Requisicao buscarPorId(@PathVariable Long id) {
        return requisicaoService.buscarPorId(id);
    }

    @PostMapping("/piso/{pisoId}")
    public Requisicao criar(@PathVariable Long pisoId) {
        return requisicaoService.criar(pisoId);
    }

    @PutMapping("/{id}/iniciar-separacao")
    public Requisicao iniciarSeparacao(@PathVariable Long id) {
        return requisicaoService.iniciarSeparacao(id);
    }

    @PutMapping("/{id}/finalizar")
    public Requisicao finalizar(@PathVariable Long id) {
        return requisicaoService.finalizar(id);
    }
}
