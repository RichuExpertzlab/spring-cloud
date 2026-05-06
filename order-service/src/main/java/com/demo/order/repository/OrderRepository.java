package com.demo.order.repository;

import com.demo.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get all orders for a specific customer email
    List<Order> findByCustomerEmail(String email);

    // Get all orders with a specific status
    List<Order> findByStatus(String status);

    // Get all orders for a specific product
    List<Order> findByProductId(Long productId);
}
