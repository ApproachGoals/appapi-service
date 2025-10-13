package com.swc.appapi_service.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        final String basicSchemeName = "BasicAuth";
        final String bearerSchemeName = "BearerToken";

        return new OpenAPI()
                .info(new Info().title("SWC Cross Platform API").version("1.0").description("API for the cross platform applications"))
                .components(new Components()
                        .addSecuritySchemes(basicSchemeName, new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")
                                .name("Basic Authentication"))
                        .addSecuritySchemes(bearerSchemeName, new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .name("Bearer Token Authentication"))
                )
                .addSecurityItem(new SecurityRequirement().addList(basicSchemeName))
                .addSecurityItem(new SecurityRequirement().addList(bearerSchemeName));
    }
}
