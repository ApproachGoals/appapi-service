package com.swc.appapi_service.config;

import com.swc.appapi_service.model.TokenValidationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "auth-service", path = "/auth-service")
public interface JwtAuthClient {
    @PostMapping("/auth/token")
    ResponseEntity<?> getToken(@RequestHeader(value= HttpHeaders.AUTHORIZATION, required = false) String basicAuthHeader);
    @PostMapping("/auth/token")
    ResponseEntity<?> login(@RequestParam String username, @RequestParam String password);
    @GetMapping("/auth/validate")
    ResponseEntity<TokenValidationResponse> validateToken(@RequestHeader(value= HttpHeaders.AUTHORIZATION, required = true) String authHeader);


}
