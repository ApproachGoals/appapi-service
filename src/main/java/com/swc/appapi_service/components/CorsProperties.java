package com.swc.appapi_service.components;

import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "cors")
@EnableConfigurationProperties
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CorsProperties {
    @Builder.Default
    private List<String> allowedOrigins = new ArrayList<>();
    @Builder.Default
    private List<String> allowedMethods = new ArrayList<>();
    @Builder.Default
    private String allowedHeaders = "*";
    @Builder.Default
    private boolean allowCredentials = true;
    @Builder.Default
    private long maxAge = 3600;

}
