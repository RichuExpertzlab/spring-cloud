package com.demo.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// This is a normal Spring Boot app PLUS it registers itself with Eureka automatically
// (Eureka client auto-registers when spring-cloud-starter-netflix-eureka-client is in pom.xml)
@SpringBootApplication
public class ProductServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }
}
