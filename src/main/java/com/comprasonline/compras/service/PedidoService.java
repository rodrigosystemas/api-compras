package com.comprasonline.compras.service;

import com.comprasonline.compras.model.entity.Cliente;
import com.comprasonline.compras.model.entity.Pedido;
import com.comprasonline.compras.repository.ClienteRepository;
import com.comprasonline.compras.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public Pedido salvarPedido(Pedido pedido) {
        // 1. Busca o cliente completo no banco para garantir que os dados existam
        Cliente clienteCompleto = clienteRepository.findById(pedido.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        // 2. Atualiza o objeto pedido com o cliente que tem todos os dados
        pedido.setCliente(clienteCompleto);

        return pedidoRepository.save(pedido);
    }

    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }
}