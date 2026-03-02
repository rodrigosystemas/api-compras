package com.comprasonline.compras.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ProdutoRequestDTO {

    @NotBlank(message = "O Nome do Produto é Obrigatório!")
    private String title;

    @NotBlank(message = "Descrição do Produto é Obrigatória!")
    private String description;

    @NotBlank(message = "Preço do Produto é Obrigatório!")
    private BigDecimal price;

    @NotNull(message = "Imagem do Produto")
    private String image;

}
