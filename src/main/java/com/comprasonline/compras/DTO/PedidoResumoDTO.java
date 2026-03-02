package com.comprasonline.compras.DTO;

import com.comprasonline.compras.model.entity.Pedido;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonPropertyOrder({ "nome", "e-mail", "endereço", "forma de pagamento" })
public class PedidoResumoDTO {

    private String nome;

    @JsonProperty("e-mail")
    private String email;

    @JsonProperty("endereço")
    private String endereco;

    @JsonProperty("forma de pagamento")
    private String formaPagamento;

    public PedidoResumoDTO(Pedido pedido) {

        if (pedido.getCliente() != null) {
            this.nome = pedido.getCliente().getRazao();
            this.email = pedido.getCliente().getEmail();
            this.endereco = pedido.getCliente().getEndereco();
        }
        this.formaPagamento = pedido.getFormaPagamento();

        this.nome = pedido.getCliente().getRazao();
        this.email = pedido.getCliente().getEmail();
        this.endereco = pedido.getCliente().getEndereco();
        this.formaPagamento = pedido.getFormaPagamento();
    }
}
