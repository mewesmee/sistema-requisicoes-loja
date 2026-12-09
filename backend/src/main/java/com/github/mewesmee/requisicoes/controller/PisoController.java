package com.github.mewesmee.requisicoes.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.mewesmee.requisicoes.model.Piso;
import com.github.mewesmee.requisicoes.service.PisoService;

@RestController
@RequestMapping("/pisos")
public class PisoController {

    private final PisoService pisoService;

    public PisoController(PisoService pisoService) {
        this.pisoService = pisoService;
    }

    @GetMapping
    public List<Piso> listarTodos() {
        return pisoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Piso buscarPorId(@PathVariable Long id) {
        return pisoService.buscarPorId(id);
    }

    @PostMapping
    public Piso salvar(@RequestBody Piso piso) {
        return pisoService.salvar(piso);
    }
}