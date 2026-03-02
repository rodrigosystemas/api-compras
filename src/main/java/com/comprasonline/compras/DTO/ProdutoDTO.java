package com.comprasonline.compras.DTO;

import lombok.Data;

@Data
public class ProdutoDTO {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String image;
}
