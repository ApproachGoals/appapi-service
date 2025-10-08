package com.swc.appapi_service.controller;

import com.swc.appapi_service.config.JwtAuthClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class ApiController {
    @Autowired
    private JwtAuthClient jwtAuthClient;
    public ResponseEntity<?> login() {

        return new ResponseEntity<>(HttpStatus.OK);
    }
    @RequestMapping(value = "/api/token", method = RequestMethod.POST)
    public ResponseEntity<?> getToken(@RequestHeader(value= HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        return jwtAuthClient.getToken(authorization);
    }
    @RequestMapping(value = "/api/token/validate", method = RequestMethod.GET)
    public ResponseEntity<?> validateToken(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = true) String authorization) {
        return jwtAuthClient.validateToken(authorization);
    }
}
