package com.github.mewesmee.requisicoes.controller;

import com.github.mewesmee.requisicoes.model.ItemRequisicao;
import com.github.mewesmee.requisicoes.service.ItemRequisicaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itens-requisicao")
public class ItemRequisicaoController {
    
    private final ItemRequisicaoService itemRequisicaoService;

    public ItemRequisicaoController(
            ItemRequisicaoService itemRequisicaoService) {
        this.itemRequisicaoService = itemRequisicaoService;
    }

    @GetMapping("/requisicao/{requisicaoId}")
    public List<ItemRequisicao> listarPorRequisicao(
        @PathVariable Long requisicaoId) {

            return itemRequisicaoService.listarPorRequisicao(requisicaoId);
        }

        @GetMapping("/{id}")
        public ItemRequisicao buscarPorId(@PathVariable Long id) {
            return itemRequisicaoService.buscarPorId(id);
        }
}
