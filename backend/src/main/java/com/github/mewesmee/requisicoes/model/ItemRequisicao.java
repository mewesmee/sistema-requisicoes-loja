package com.github.mewesmee.requisicoes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

@Entity
@Table(
    name="itens_requisicao",
    uniqueConstraints= {
        @UniqueConstraint(
            name="uk_item_requisicao_produto",
            columnNames= {"requisicao_id", "produto_id"}
        )
    }
)
public class ItemRequisicao {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="requisicao_id", nullable=false)
    private Requisicao requisicao;

    @ManyToOne
    @JoinColumn(name="produto_id", nullable=false)
    private Produto produto;
    
    @Column(nullable=false)
    private Integer quantidadeSolicitada;

    @Column(nullable=false)
    private Integer quantidadeSeparada = 0;

    @Version
    private Long versao;

    public ItemRequisicao() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Requisicao getRequisicao() {
        return requisicao;
    }

    public void setRequisicao(Requisicao requisicao) {
        this.requisicao = requisicao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidadeSolicitada() {
        return quantidadeSolicitada;
    }

    public void setQuantidadeSolicitada(Integer quantidadeSolicitada) {
        this.quantidadeSolicitada = quantidadeSolicitada;
    }

    public Integer getQuantidadeSeparada() {
        return quantidadeSeparada;
    }

    public void setQuantidadeSeparada(Integer quantidadeSeparada) {
        this.quantidadeSeparada = quantidadeSeparada;
    }

    public Long getVersao() {
        return versao;
    }

    public void setVersao(Long versao) {
        this.versao = versao;
    }
}
