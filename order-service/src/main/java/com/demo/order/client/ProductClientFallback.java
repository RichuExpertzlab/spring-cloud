package com.demo.order.client;

import com.demo.order.model.ProductDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

// This class is called when Product Service is NOT AVAILABLE
// This is the Circuit Breaker fallback pattern
// Instead of crashing, we return safe default values
@Component
public class ProductClientFallback implements ProductClient {

    @Override
    public List<ProductDTO> getAllProducts() {
        // Product service is down - return empty list
        System.out.println("⚠️  Product Service is DOWN! Returning empty list.");
        return Collections.emptyList();
    }

    @Override
    public ResponseEntity<ProductDTO> getProductById(Long id) {
        // Product service is down - return null product
        System.out.println("⚠️  Product Service is DOWN! Cannot fetch product " + id);
        return ResponseEntity.ok(null);
    }

    @Override
    public ResponseEntity<String> reduceStock(Long id, int quantity) {
        System.out.println("⚠️  Product Service is DOWN! Cannot reduce stock.");
        return ResponseEntity.ok("Product service unavailable - stock not reduced");
    }
}
