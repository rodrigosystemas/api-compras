package com.comprasonline.compras.service;

import com.comprasonline.compras.DTO.ProdutoDTO;
import com.comprasonline.compras.DTO.ProdutoResponseDTO;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

@Service
public class ProdutoService {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String API_URL = "https://fakestoreapi.com/products";

    public List<ProdutoResponseDTO> getProductsNormalized() throws Exception {

        URL url = new URL(API_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.connect();

        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new RuntimeException("Erro ao conectar com a API: " + responseCode);
        }

        StringBuilder inline = new StringBuilder();
        Scanner scanner = new Scanner(url.openStream());
        while (scanner.hasNext()) {
            inline.append(scanner.nextLine());
        }
        scanner.close();

        ProdutoDTO[] externalProducts = objectMapper.readValue(inline.toString(), ProdutoDTO[].class);

        return Arrays.stream(externalProducts)
                .map(ProdutoResponseDTO::new)
                .collect(Collectors.toList());
    }
}
