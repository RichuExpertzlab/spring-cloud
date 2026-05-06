package com.demo.product.repository;

import com.demo.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// JpaRepository gives you FREE methods:
// findAll(), findById(), save(), deleteById(), count(), existsById() etc.
// You don't need to write SQL for basic operations!
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring Data JPA creates the SQL automatically from method names!
    // findByCategory → SELECT * FROM products WHERE category = ?
    List<Product> findByCategory(String category);

    // findByPriceLessThan → SELECT * FROM products WHERE price < ?
    List<Product> findByPriceLessThan(Double price);

    // findByNameContainingIgnoreCase → search by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);
}
