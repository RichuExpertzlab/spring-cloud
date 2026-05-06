package com.demo.product.controller;

import com.demo.product.model.Product;
import com.demo.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController → handles HTTP requests, returns JSON automatically
// @RequestMapping → all endpoints start with /products
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // This value comes from Config Server! (see product-service.yml → app.message)
    @Value("${app.message:Default message}")
    private String message;

    // ── GET /products ──────────────────────────────────────────────
    // Get all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    // ── GET /products/1 ────────────────────────────────────────────
    // Get one product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)                           // Found → 200 OK
                .orElse(ResponseEntity.notFound().build());        // Not found → 404
    }

    // ── GET /products/category/Electronics ────────────────────────
    // Filter by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }

    // ── POST /products ─────────────────────────────────────────────
    // Create a new product
    // @Valid triggers the validation annotations on Product model
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product created = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);  // 201 Created
    }

    // ── PUT /products/1 ────────────────────────────────────────────
    // Update a product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {
        return productService.updateProduct(id, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ── DELETE /products/1 ─────────────────────────────────────────
    // Delete a product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.ok("Product deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }

    // ── PUT /products/1/reduce-stock?quantity=2 ────────────────────
    // Used by Order Service to reduce stock when order is placed
    @PutMapping("/{id}/reduce-stock")
    public ResponseEntity<String> reduceStock(
            @PathVariable Long id,
            @RequestParam int quantity) {
        if (productService.reduceStock(id, quantity)) {
            return ResponseEntity.ok("Stock reduced successfully");
        }
        return ResponseEntity.badRequest().body("Insufficient stock or product not found");
    }

    // ── GET /products/config-message ──────────────────────────────
    // Test endpoint to verify Config Server is working
    @GetMapping("/config-message")
    public ResponseEntity<String> getConfigMessage() {
        return ResponseEntity.ok(message);  // Shows message from Config Server
    }
}
