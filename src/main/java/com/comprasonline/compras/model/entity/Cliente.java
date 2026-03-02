package com.comprasonline.compras.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O CNPJ do cliente é obrigatório")
    private String cnpj;

    @NotBlank(message = "A Razão do cliente é obrigatório")
    private String razao;

    private String email;

    private String telefone;

    private String endereco;

    private String bairro;

    private String cidade;

    private String uf;
}
