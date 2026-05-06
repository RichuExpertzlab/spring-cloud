package com.demo.product.service;

import com.demo.product.model.Product;
import com.demo.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// CommandLineRunner runs automatically when the app starts
// This inserts sample data so you can test immediately
@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only insert if database is empty
        if (productRepository.count() == 0) {
            productRepository.save(new Product(null, "Laptop Pro",
                    "High performance laptop", 999.99, 50, "Electronics"));

            productRepository.save(new Product(null, "Wireless Mouse",
                    "Ergonomic wireless mouse", 29.99, 200, "Electronics"));

            productRepository.save(new Product(null, "Java Programming Book",
                    "Complete guide to Java", 49.99, 100, "Books"));

            productRepository.save(new Product(null, "Spring Boot Guide",
                    "Master Spring Boot and Spring Cloud", 59.99, 75, "Books"));

            productRepository.save(new Product(null, "Standing Desk",
                    "Adjustable standing desk", 349.99, 20, "Furniture"));

            System.out.println("✅ Sample products loaded into database!");
        }
    }
}
