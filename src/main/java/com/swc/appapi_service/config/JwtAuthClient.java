package com.swc.appapi_service.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "auth-service")
public interface JwtAuthClient {
    @PostMapping("/auth/token")
    ResponseEntity<?> getToken(@RequestHeader(value= HttpHeaders.AUTHORIZATION, required = false) String basicAuthHeader);
    @GetMapping("/auth/validate")
    ResponseEntity<?> validateToken(@RequestHeader(value= HttpHeaders.AUTHORIZATION, required = true) String authHeader);
}
