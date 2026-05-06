package com.demo.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// API Gateway is the SINGLE ENTRY POINT for all client requests
// Client calls Gateway → Gateway routes to the correct microservice
// No @EnableDiscoveryClient needed in newer Spring Cloud versions (auto-detected)
@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
