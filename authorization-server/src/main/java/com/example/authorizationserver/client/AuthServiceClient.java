// authorizationserver/client/AuthServiceClient.java
package com.example.authorizationserver.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "authorization-service", path = "/auth")
public interface AuthServiceClient {
    
    @PostMapping("/validate")
    Map<String, Object> validateUser(
            @RequestHeader String username,
            @RequestHeader String password,
            @RequestHeader String role,
            @RequestBody String requestPath);
}