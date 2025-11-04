package com.example.gateway_server.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config> {

    private static final Logger log = LoggerFactory.getLogger(AuthFilter.class);
    private final WebClient webClient;

    public AuthFilter(WebClient.Builder webClientBuilder) {
        super(Config.class);
        this.webClient = webClientBuilder.build();
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String path = exchange.getRequest().getPath().toString();
            String method = exchange.getRequest().getMethod().toString();
            
            log.info("=== AUTH FILTER STARTED ===");
            log.info("Path: {}, Method: {}", path, method);

            
            if (!path.contains("/product-composite")) {
                log.info("Skipping auth for non-product-composite path");
                return chain.filter(exchange);
            }

            
            String username = exchange.getRequest().getHeaders().getFirst("username");
            String password = exchange.getRequest().getHeaders().getFirst("password");
            String role = exchange.getRequest().getHeaders().getFirst("role");

            log.info("Extracted headers - Username: {}, Role: {}, Method: {}", username, role, method);

            
            if ("USER".equals(role) && !"GET".equals(method)) {
                log.warn("🚫 USER role attempted {} operation - BLOCKED", method);
                return onError(exchange, "USER role can only perform GET operations. " + method + " not allowed.", HttpStatus.FORBIDDEN);
            }

            
            if (username == null || password == null || role == null) {
                log.warn("Missing authentication headers");
                return onError(exchange, "Missing authentication headers. Required: username, password, role", HttpStatus.UNAUTHORIZED);
            }

            
            log.info("Calling authorization service...");
            return webClient.post()
                    .uri("http://localhost:9000/auth/validate")
                    .header("username", username)
                    .header("password", password)
                    .header("role", role)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue("{\"path\": \"" + path + "\"}")
                    .retrieve()
                    .bodyToMono(Map.class)
                    .flatMap(validationResponse -> {
                        log.info("Auth service response: {}", validationResponse);
                        
                        if (Boolean.TRUE.equals(validationResponse.get("valid"))) {
                            log.info("✅ User {} authorized with role {}", username, role);
                            return chain.filter(exchange);
                        } else {
                            log.warn("❌ User {} NOT authorized", username);
                            return onError(exchange, "Invalid credentials or insufficient permissions", HttpStatus.FORBIDDEN);
                        }
                    })
                    .onErrorResume(e -> {
                        log.error("🚨 Error calling auth service: {}", e.getMessage());
                        
                        log.warn("⚠️  Auth service unavailable - Allowing access for testing");
                        return chain.filter(exchange);
                    });
        };
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        log.error("🔒 Authentication blocked: {}", err);
        exchange.getResponse().setStatusCode(httpStatus);
        exchange.getResponse().getHeaders().add("X-Auth-Error", err);
        return exchange.getResponse().setComplete();
    }

    public static class Config {
        
    }
}