# Spring Cloud Complete Demo - Beginner Guide

## What We Built

```
Your Browser / Postman
        |
        | (all requests go here)
        ▼
   API GATEWAY :8080          ← Single entry point
        |
   ┌────┴────┐
   ▼         ▼
Product    Order              ← Business services
Service    Service
:8081      :8082
              |
              └──[Feign]──► Product Service   ← Order calls Product
                                               to check stock

All services:
  → Register with Eureka :8761  (service discovery)
  → Get config from Config Server :8888  (centralized config)
```

---

## Requirements

- Java 17+  →  `java -version`
- Maven 3.8+  →  `mvn -version`
- Docker (optional, for Docker run)

---

## Run Without Docker (Recommended for Beginners)

### Step 1: Build everything
```bash
cd spring-cloud-demo
mvn clean install -DskipTests
```

### Step 2: Start Config Server FIRST
```bash
cd config-server
mvn spring-boot:run
# Wait until you see: "Started ConfigServerApplication"
# Test: http://localhost:8888/product-service/default
```

### Step 3: Start Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
# Wait until started
# Dashboard: http://localhost:8761
```

### Step 4: Start Product Service
```bash
cd product-service
mvn spring-boot:run
# Test: http://localhost:8081/products
```

### Step 5: Start Order Service
```bash
cd order-service
mvn spring-boot:run
# Test: http://localhost:8082/orders
```

### Step 6: Start API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```

---

## Run With Docker (One Command!)

```bash
cd spring-cloud-demo
docker-compose up --build
```

---

## Test the APIs

All requests go through the GATEWAY on port 8080.

### Test Product Service (via Gateway)

**Get all products:**
```
GET http://localhost:8080/api/products
```

**Get single product:**
```
GET http://localhost:8080/api/products/1
```

**Create product:**
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
  "name": "Keyboard",
  "description": "Mechanical keyboard",
  "price": 79.99,
  "stock": 150,
  "category": "Electronics"
}
```

**Update product:**
```
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
  "name": "Laptop Pro Updated",
  "description": "Updated description",
  "price": 1099.99,
  "stock": 45,
  "category": "Electronics"
}
```

**Delete product:**
```
DELETE http://localhost:8080/api/products/1
```

---

### Test Order Service (via Gateway)

**Place an order:**
```
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "productId": 1,
  "customerName": "John Doe",
  "customerEmail": "john@example.com",
  "quantity": 2
}
```

**Get all orders:**
```
GET http://localhost:8080/api/orders
```

**Get orders by customer:**
```
GET http://localhost:8080/api/orders/customer?email=john@example.com
```

**Update order status:**
```
PUT http://localhost:8080/api/orders/1/status?status=SHIPPED
```

**Cancel order:**
```
DELETE http://localhost:8080/api/orders/1/cancel
```

---

### Verify Config Server is Working
```
GET http://localhost:8081/products/config-message
```
Should return: "Hello from Config Server! Product Service is running."

---

## Useful URLs

| URL | Description |
|-----|-------------|
| http://localhost:8761 | Eureka Dashboard - see all registered services |
| http://localhost:8888/product-service/default | Config for product-service |
| http://localhost:8888/order-service/default | Config for order-service |
| http://localhost:8081/h2-console | Product Service database (H2) |
| http://localhost:8082/h2-console | Order Service database (H2) |
| http://localhost:8081/actuator/health | Product Service health |
| http://localhost:8080/actuator/gateway/routes | All gateway routes |

---

## How It All Works Together

1. **Config Server** stores all configuration in one place
   - `config-server/src/main/resources/config/product-service.yml`
   - `config-server/src/main/resources/config/order-service.yml`

2. **Eureka Server** is the "phone book" - all services register here
   - When Order Service needs Product Service, it asks Eureka for the address

3. **API Gateway** is the front door - all requests come here first
   - `GET /api/products/**` → routes to product-service
   - `GET /api/orders/**` → routes to order-service

4. **Product Service** manages products with a database
   - Has CRUD endpoints
   - Loads sample data on startup

5. **Order Service** manages orders
   - Calls Product Service via **Feign** (like a local method call)
   - Has **Circuit Breaker** - if Product Service is down, uses fallback

---

## Project Structure

```
spring-cloud-demo/
├── pom.xml                          ← Parent POM (manages versions)
├── docker-compose.yml               ← Run everything with one command
│
├── config-server/                   ← Port 8888
│   └── src/main/resources/
│       ├── application.yml
│       └── config/
│           ├── product-service.yml  ← Config FOR product-service
│           └── order-service.yml   ← Config FOR order-service
│
├── eureka-server/                   ← Port 8761
│   └── EurekaServerApplication.java
│
├── api-gateway/                     ← Port 8080
│   ├── ApiGatewayApplication.java
│   ├── LoggingFilter.java
│   └── application.yml             ← Route definitions
│
├── product-service/                 ← Port 8081
│   ├── model/Product.java
│   ├── repository/ProductRepository.java
│   ├── service/ProductService.java
│   └── controller/ProductController.java
│
└── order-service/                   ← Port 8082
    ├── model/Order.java
    ├── model/ProductDTO.java
    ├── client/ProductClient.java    ← Feign client
    ├── client/ProductClientFallback.java  ← Circuit breaker fallback
    ├── service/OrderService.java
    └── controller/OrderController.java
```
