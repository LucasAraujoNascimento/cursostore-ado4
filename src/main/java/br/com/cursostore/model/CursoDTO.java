package br.com.cursostore.model;

import br.com.cursostore.entity.CursoEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CursoDTO {

    private Long id;
    private String nome;
    private String descricao;
    private Integer cargaHoraria;
    private BigDecimal preco;
    private LocalDateTime dataCriacao;

    public static CursoDTO deEntidade(CursoEntity e) {
        CursoDTO dto = new CursoDTO();
        dto.id = e.getId();
        dto.nome = e.getNome();
        dto.descricao = e.getDescricao();
        dto.cargaHoraria = e.getCargaHoraria();
        dto.preco = e.getPreco();
        dto.dataCriacao = e.getDataCriacao();
        return dto;
    }

    public CursoEntity paraEntidade() {
        CursoEntity e = new CursoEntity();
        e.setId(id);
        e.setNome(nome);
        e.setDescricao(descricao);
        e.setCargaHoraria(cargaHoraria);
        e.setPreco(preco);
        e.setDataCriacao(dataCriacao);
        return e;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Integer getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(Integer cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}