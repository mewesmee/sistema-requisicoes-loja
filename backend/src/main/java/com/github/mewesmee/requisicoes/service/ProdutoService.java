
package com.github.mewesmee.requisicoes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.mewesmee.requisicoes.model.Produto;
import com.github.mewesmee.requisicoes.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarPorLoja(Long lojaId) {
        return produtoRepository.findByLojaId(lojaId);
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Produto não encontrado"));
    }

    public Produto salvar(Produto produto) {

        boolean codigoExiste = produtoRepository
                .existsByCodigoAndLojaId(
                        produto.getCodigo(),
                        produto.getLoja().getId());

        if (codigoExiste) {
            throw new RuntimeException(
                    "Já existe um produto com esse código nesta loja");
        }

        return produtoRepository.save(produto);
    }
}
