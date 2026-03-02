package com.comprasonline.compras.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "produtos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, unique = true)
    private String nome;

    @Column(name = "descricao", nullable = false, unique = true)
    private String descricao;

    @Column(name = "unid", nullable = false)
    private String unid;

    @Column(name = "estoque", nullable = false)
    private BigDecimal estoque;

    @Column(name = "preco", nullable = false)
    private BigDecimal preco;

    @Column(name = "imagem", nullable = false)
    private String imagem;

}
