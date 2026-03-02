package com.comprasonline.compras.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({ "id", "nome", "descricao", "preco", "estoque", "imagem" })
public class ProdutoResponseDTO {
    private Long id;
    private String nome;
    @JsonProperty("descrição")
    private String descricao;
    @JsonProperty("preço (R$)")
    private String preco;
    private String estoque;
    private String imagem;

    public ProdutoResponseDTO(ProdutoDTO dto) {
        this.id = dto.getId();
        this.nome = dto.getTitle();
        this.descricao = dto.getDescription();
        this.preco = String.format("R$ %.2f", dto.getPrice());
        this.estoque = String.valueOf((int) (Math.random() * 100) + 1);
        this.imagem = dto.getImage();
    }
}
