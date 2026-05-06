package com.demo.order.service;

import com.demo.order.client.ProductClient;
import com.demo.order.model.Order;
import com.demo.order.model.ProductDTO;
import com.demo.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // Feign Client - calls Product Service automatically
    @Autowired
    private ProductClient productClient;

    // Create a new order
    // This method: 1) Validates product exists, 2) Checks stock, 3) Saves order, 4) Reduces stock
    public Order createOrder(Order order) {

        // Step 1: Call Product Service to get product details (via Feign)
        ResponseEntity<ProductDTO> response = productClient.getProductById(order.getProductId());
        ProductDTO product = response.getBody();

        // Step 2: Check if product exists
        if (product == null) {
            throw new RuntimeException("Product not found with ID: " + order.getProductId());
        }

        // Step 3: Check if enough stock available
        if (product.getStock() < order.getQuantity()) {
            throw new RuntimeException("Insufficient stock! Available: "
                    + product.getStock() + ", Requested: " + order.getQuantity());
        }

        // Step 4: Set order details from product info
        order.setProductName(product.getName());
        order.setTotalPrice(product.getPrice() * order.getQuantity());
        order.setStatus("CONFIRMED");

        // Step 5: Save order to database
        Order savedOrder = orderRepository.save(order);

        // Step 6: Reduce stock in Product Service (via Feign call)
        productClient.reduceStock(order.getProductId(), order.getQuantity());

        System.out.println("✅ Order created: " + savedOrder.getId()
                + " for product: " + product.getName());

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getOrdersByEmail(String email) {
        return orderRepository.findByCustomerEmail(email);
    }

    public Optional<Order> updateOrderStatus(Long id, String status) {
        return orderRepository.findById(id).map(order -> {
            order.setStatus(status);
            return orderRepository.save(order);
        });
    }

    public boolean cancelOrder(Long id) {
        return orderRepository.findById(id).map(order -> {
            if ("PENDING".equals(order.getStatus()) || "CONFIRMED".equals(order.getStatus())) {
                order.setStatus("CANCELLED");
                orderRepository.save(order);
                return true;
            }
            return false;
        }).orElse(false);
    }
}
