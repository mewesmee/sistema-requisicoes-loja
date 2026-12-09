package com.github.mewesmee.requisicoes.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.mewesmee.requisicoes.model.Loja;
import com.github.mewesmee.requisicoes.model.Piso;
import com.github.mewesmee.requisicoes.service.LojaService;
import com.github.mewesmee.requisicoes.service.PisoService;

@RestController
@RequestMapping("/lojas")
public class LojaController {

    private final LojaService lojaService;

    private final PisoService pisoService;

    public LojaController(LojaService lojaService, PisoService pisoService) {
        this.lojaService = lojaService;
        this.pisoService = pisoService;
    }

    @GetMapping
    public List<Loja> listarTodos() {
        return lojaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Loja buscarPorId(@PathVariable Long id) {
        return lojaService.buscarPorId(id);
    }

    @GetMapping("/{lojaId}/pisos")
    public List<Piso> listarPisosDaLoja(@PathVariable Long lojaId) {
        return pisoService.listarPorLoja(lojaId);
    } 

    @PostMapping
    public Loja salvar(@RequestBody Loja loja) {
        return lojaService.salvar(loja);
    }
}