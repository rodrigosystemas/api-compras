package com.comprasonline.compras.controller;

import com.comprasonline.compras.DTO.ProdutoResponseDTO;
import com.comprasonline.compras.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProdutoController {

    @Autowired
    private ProdutoService productService;

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> getAll() {
        try {
            List<ProdutoResponseDTO> products = productService.getProductsNormalized();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}
