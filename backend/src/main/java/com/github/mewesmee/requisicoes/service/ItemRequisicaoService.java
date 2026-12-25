package com.github.mewesmee.requisicoes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.mewesmee.requisicoes.model.ItemRequisicao;
import com.github.mewesmee.requisicoes.model.Produto;
import com.github.mewesmee.requisicoes.model.Requisicao;
import com.github.mewesmee.requisicoes.model.StatusRequisicao;
import com.github.mewesmee.requisicoes.repository.ItemRequisicaoRepository;
import com.github.mewesmee.requisicoes.repository.ProdutoRepository;
import com.github.mewesmee.requisicoes.repository.RequisicaoRepository;

@Service
public class ItemRequisicaoService {

    private final ItemRequisicaoRepository itemRequisicaoRepository;
    private final RequisicaoRepository requisicaoRepository;
    private final ProdutoRepository produtoRepository;
    
     public ItemRequisicaoService(
            ItemRequisicaoRepository itemRequisicaoRepository,
            RequisicaoRepository requisicaoRepository,
            ProdutoRepository produtoRepository) {
        this.itemRequisicaoRepository = itemRequisicaoRepository;
        this.requisicaoRepository = requisicaoRepository;
        this.produtoRepository = produtoRepository;
    }

    public List<ItemRequisicao> listarPorRequisicao(Long requisicaoId) {
        return itemRequisicaoRepository.findByRequisicaoId(requisicaoId);
    }

    public ItemRequisicao buscarPorId(Long id) {
        return itemRequisicaoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Item da requisição não encontrado"));
    }

    public ItemRequisicao adicionarProduto(
            Long requisicaoId,
            Long produtoId,
            Integer quantidadeSolicitada) {

        Requisicao requisicao = requisicaoRepository.findById(requisicaoId)
                .orElseThrow(() ->
                        new RuntimeException("Requisição não encontrada"));

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() ->
                        new RuntimeException("Produto não encontrado"));

        if (requisicao.getStatusRequisicao() != StatusRequisicao.EM_ANDAMENTO) {

            throw new RuntimeException(
                    "Não é possível adicionar produtos nesta requisição");
        }

        if (!produto.getLoja().getId()
                .equals(requisicao.getPiso().getLoja().getId())) {

            throw new RuntimeException(
                    "O produto não pertence à loja desta requisição");
        }

        if (quantidadeSolicitada == null || quantidadeSolicitada <=0) {
            throw new RuntimeException(
                    "A quantidade solicitada deve ser maior que zero"
            );
        }

        if (itemRequisicaoRepository
                .findByRequisicaoIdAndProdutoId(requisicaoId, produtoId)
                .isPresent()) {
            throw new RuntimeException(
                    "Este produto já está adicionado à requisição"
            );
        }

        ItemRequisicao item = new ItemRequisicao();

        item.setRequisicao(requisicao);
        item.setProduto(produto);
        item.setQuantidadeSolicitada(quantidadeSolicitada);
        item.setQuantidadeSeparada(0);

        return itemRequisicaoRepository.save(item);
    }

    public ItemRequisicao atualizarQuantidadeSolicitada(
            Long itemId,
            Integer quantidadeSolicitada) {

         ItemRequisicao item = buscarPorId(itemId);

         if (item.getRequisicao().getStatusRequisicao() != StatusRequisicao.EM_ANDAMENTO) {

             throw new RuntimeException(
                     "Não é possível alterar a solicitação nesta etapa");
         }

         if (quantidadeSolicitada == null || quantidadeSolicitada <= 0) {
             throw new RuntimeException(
                     "A quantidade solicitada de ser maior que zero");
         }

         item.setQuantidadeSolicitada(quantidadeSolicitada);

         return itemRequisicaoRepository.save(item);
    }

    public ItemRequisicao atualizarQuantidadeSeparada(
        Long itemId,
        Integer quantidadeSeparada) {

    ItemRequisicao item = buscarPorId(itemId);

    if (item.getRequisicao().getStatusRequisicao()
            != StatusRequisicao.EM_SEPARACAO) {

        throw new RuntimeException(
                "Não é possível atualizar a separação nesta etapa");
    }

    if (quantidadeSeparada == null || quantidadeSeparada < 0) {
        throw new RuntimeException(
                "A quantidade separada não pode ser negativa");
    }

    if (quantidadeSeparada > item.getQuantidadeSolicitada()) {
        throw new RuntimeException(
                "A quantidade separada não pode ser maior que a solicitada");
    }

    item.setQuantidadeSeparada(quantidadeSeparada);

    return itemRequisicaoRepository.save(item);
    }

    public ItemRequisicao limparQuantidadeSeparada(Long itemId) {

         ItemRequisicao item = buscarPorId(itemId);

         if (item.getRequisicao().getStatusRequisicao()
                 != StatusRequisicao.EM_SEPARACAO) {

             throw new RuntimeException(
                     "Não é possível limpar a separação nesta etapa");
         }

         item.setQuantidadeSeparada(0);

         return itemRequisicaoRepository.save(item);
    }
}
