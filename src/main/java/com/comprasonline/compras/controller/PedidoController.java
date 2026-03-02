package com.comprasonline.compras.controller;

import com.comprasonline.compras.DTO.PedidoResumoDTO;
import com.comprasonline.compras.model.entity.Pedido;
import com.comprasonline.compras.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoResumoDTO> salvarPedido(@Valid @RequestBody Pedido pedido){

        Pedido pedidoSalvo = pedidoService.salvarPedido(pedido);
        PedidoResumoDTO resumo = new PedidoResumoDTO(pedidoSalvo);

        return ResponseEntity.status(HttpStatus.CREATED).body(resumo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> getOrder(@PathVariable Long id) {
        return pedidoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
