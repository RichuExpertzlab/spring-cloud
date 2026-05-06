package com.demo.order.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// This is a copy of Product from product-service
// Order Service needs to know what a Product looks like when calling Product Service API
// We use a DTO (Data Transfer Object) - a simple class to hold the response data
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private String category;
}
