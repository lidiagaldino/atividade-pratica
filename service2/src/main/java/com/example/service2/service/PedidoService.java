package com.example.service2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class PedidoService {

    @Autowired
    private RestTemplate restTemplate;

    public Object buscarPedido(Long id) {

        String url = "http://produto-service:8080/produtos/" + id;

        try {
            ResponseEntity<Object> response =
                    restTemplate.getForEntity(url, Object.class);

            Map<String, Object> pedido = new HashMap<>();
            pedido.put("pedidoId", id);
            pedido.put("produto", response.getBody());

            return pedido;

        } catch (Exception e) {
            return "Erro ao comunicar com Produto Service: " + e.getMessage();
        }
    }
}