package com.demo.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

// This filter runs for EVERY request that comes through the Gateway
// It logs the request - great for beginners to see what's happening
@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // Log incoming request
        String path = exchange.getRequest().getPath().toString();
        String method = exchange.getRequest().getMethod().toString();
        logger.info(">>> Gateway Request: [{}] {}", method, path);

        // Continue to the actual service
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            // Log response status after service responds
            int statusCode = exchange.getResponse().getStatusCode().value();
            logger.info("<<< Gateway Response: {} for [{}] {}", statusCode, method, path);
        }));
    }

    @Override
    public int getOrder() {
        return -1; // Run this filter first (lower number = higher priority)
    }
}
