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

    @PostMapping("/requisicao/{requisicaoId}/produto/{produtoId}")
    public ItemRequisicao adicionarProduto(
            @PathVariable Long requisicaoId,
            @PathVariable Long produtoId,
            @RequestParam Integer quantidadeSolicitada) {

        return itemRequisicaoService.adicionarProduto(
                requisicaoId,
                produtoId,
                quantidadeSolicitada
        );
    }

    @PutMapping("/{itemId}/quantidade-solicitada")
    public ItemRequisicao atualizarQuantidadeSolicitada(
            @PathVariable Long itemId,
            @RequestParam Integer quantidadeSeparada) {

        return itemRequisicaoService.atualizarQuantidadeSeparada(
                itemId,
                quantidadeSeparada
        );
    }

    @PutMapping("/{itemId}/limpar-separacao")
    public ItemRequisicao limparQuantidadeSeparada(@PathVariable Long itemId) {

        return itemRequisicaoService.limparQuantidadeSeparada(itemId);
    }
}
