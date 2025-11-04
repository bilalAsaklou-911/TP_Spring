// authorizationserver/controller/AuthController.java
package com.example.authorizationserver.controller;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/validate")
    public Map<String, Object> validateTokenAndRole(
            @RequestHeader String username,
            @RequestHeader String password,
            @RequestHeader String role,
            @RequestBody(required = false) String requestPath) {
        
        // Qui implementeremo la logica di validazione
        // Per ora restituiamo una risposta fittizia
        return Map.of(
            "valid", true,
            "username", username,
            "role", role,
            "authorities", "ROLE_" + role
        );
    }

    @GetMapping("/user")
    public Map<String, Object> getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) {
        return Map.of(
            "username", userDetails.getUsername(),
            "authorities", userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList())
        );
    }
}