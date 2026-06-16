package com.ecommerce.bff.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BffController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ms.productos.url:http://localhost:8081}")
    private String msProductosUrl;

    @Value("${ms.pedidos.url:http://localhost:8082}")
    private String msPedidosUrl;

    // ---- PRODUCTOS ----
    @GetMapping("/productos")
    public ResponseEntity<?> getProductos() {
        return restTemplate.getForEntity(msProductosUrl + "/api/productos", Object.class);
    }

    @GetMapping("/productos/{id}")
    public ResponseEntity<?> getProducto(@PathVariable Long id) {
        return restTemplate.getForEntity(msProductosUrl + "/api/productos/" + id, Object.class);
    }

    @PostMapping("/productos")
    public ResponseEntity<?> createProducto(@RequestBody Object body) {
        return restTemplate.postForEntity(msProductosUrl + "/api/productos", body, Object.class);
    }

    @PutMapping("/productos/{id}")
    public ResponseEntity<?> updateProducto(@PathVariable Long id, @RequestBody Object body) {
        HttpEntity<Object> entity = new HttpEntity<>(body);
        return restTemplate.exchange(msProductosUrl + "/api/productos/" + id, HttpMethod.PUT, entity, Object.class);
    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<?> deleteProducto(@PathVariable Long id) {
        restTemplate.delete(msProductosUrl + "/api/productos/" + id);
        return ResponseEntity.noContent().build();
    }

    // ---- PEDIDOS ----
    @GetMapping("/pedidos")
    public ResponseEntity<?> getPedidos() {
        return restTemplate.getForEntity(msPedidosUrl + "/api/pedidos", Object.class);
    }

    @PostMapping("/pedidos")
    public ResponseEntity<?> createPedido(@RequestBody Object body) {
        return restTemplate.postForEntity(msPedidosUrl + "/api/pedidos", body, Object.class);
    }

    @PatchMapping("/pedidos/{id}/estado")
    public ResponseEntity<?> updateEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body);
        return restTemplate.exchange(msPedidosUrl + "/api/pedidos/" + id + "/estado", HttpMethod.PATCH, entity, Object.class);
    }
}
