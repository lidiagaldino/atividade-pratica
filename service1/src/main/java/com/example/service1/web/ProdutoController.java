package com.example.service1.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduto(@PathVariable Long id) throws InterruptedException {

        Thread.sleep(2000);

        if (id == 99) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Produto não encontrado");
        }

        Map<String, Object> produto = new HashMap<>();
        produto.put("id", id);
        produto.put("nome", "Produto " + id);
        produto.put("preco", 100.0 * id);

        return ResponseEntity.ok(produto);
    }
}