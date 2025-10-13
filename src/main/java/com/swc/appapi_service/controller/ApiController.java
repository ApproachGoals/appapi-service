package com.swc.appapi_service.controller;

import com.swc.appapi_service.config.JwtAuthClient;
import com.swc.appapi_service.model.TokenValidationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@RestController
@Slf4j
@Schema(name = "api gateway urls")
public class ApiController {
    @Autowired
    private JwtAuthClient jwtAuthClient;
    public ResponseEntity<?> login() {

        return new ResponseEntity<>(HttpStatus.OK);
    }
    @Operation(summary = "Get token using Basic Auth")
    @RequestMapping(value = "/api/token", method = RequestMethod.POST)
    public ResponseEntity<?> getToken(
            @Parameter(hidden = true)
            @RequestHeader(value= HttpHeaders.AUTHORIZATION, required = false)
            String authorization) {
        log.debug("Received Authorization header: {}", authorization);
        return jwtAuthClient.getToken(authorization);
    }
    @Operation(summary = "Login with username and password")
    @RequestMapping(value = "/api/login", method = RequestMethod.POST)
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password) {
        String basicAuth = "Basic "+ Base64.getEncoder().encodeToString((username+":"+password).getBytes(StandardCharsets.UTF_8));
        log.debug("Generated Basic Auth: {}", basicAuth);
        return jwtAuthClient.getToken(basicAuth);
        //return jwtAuthClient.login(username, password);
    }
    @Operation(summary = "Validate the token")
    @RequestMapping(value = "/api/token/validate", method = RequestMethod.GET)
    public ResponseEntity<TokenValidationResponse> validateToken(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = true) String authorization) {
        return jwtAuthClient.validateToken(authorization);
    }
    @Operation(summary = "Check the availability of the api")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Api is available"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Api is offline"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal error"
            )
    })
    @RequestMapping(value = "/api/ping", method = RequestMethod.GET)
    public ResponseEntity<?> ping(){
        return ResponseEntity.ok().build();
    }
}
