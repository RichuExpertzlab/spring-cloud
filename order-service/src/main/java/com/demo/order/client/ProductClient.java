package com.demo.order.client;

import com.demo.order.model.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @FeignClient → This interface becomes an HTTP client automatically!
// name = "product-service" → Feign asks Eureka for the address of "product-service"
// No hardcoded URL needed! Eureka handles service discovery.
// fallback = ProductClientFallback.class → What to do if product-service is DOWN
@FeignClient(name = "product-service", fallback = ProductClientFallback.class)
public interface ProductClient {

    // This method calls: GET http://product-service/products
    // It looks like a local method, but it's actually an HTTP call!
    @GetMapping("/products")
    List<ProductDTO> getAllProducts();

    // This method calls: GET http://product-service/products/{id}
    @GetMapping("/products/{id}")
    ResponseEntity<ProductDTO> getProductById(@PathVariable Long id);

    // This method calls: PUT http://product-service/products/{id}/reduce-stock?quantity=2
    @PutMapping("/products/{id}/reduce-stock")
    ResponseEntity<String> reduceStock(@PathVariable Long id, @RequestParam int quantity);
}
