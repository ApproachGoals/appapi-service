package com.swc.appapi_service.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.swc.appapi_service.components.CorsProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class CorsConfig {
    private final Logger logger = LoggerFactory.getLogger(CorsConfig.class);
    private final CorsProperties corsProperties;
    private final Environment environment;

    @Autowired
    public CorsConfig(CorsProperties corsProperties, Environment environment) {
        this.corsProperties = corsProperties;
        this.environment = environment;

        // 记录所有配置属性
        logger.info("=== CORS configurations begin ===");
        logger.info("load CORS configurations: allowedOrigins = {}", corsProperties.getAllowedOrigins());
        logger.info("load CORS configurations: allowedMethods = {}", corsProperties.getAllowedMethods());

        // 检查特定的 CORS 属性
        //checkProperty("cors.allowed-origins");
        //checkProperty("cors.allowed-methods");
        checkProperty("cors.allow-credentials");
        checkProperty("cors.max-age");

        logger.info("=== CORS configurations end ===");
    }
    private void checkProperty(String propertyName) {
        String value = environment.getProperty(propertyName);
        logger.info("{} = {}", propertyName, value);
    }
    @Bean
    public CorsFilter corsFilter() {
        logger.info("CORS configs: allowedOrigins = {}", corsProperties.getAllowedOrigins());

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(corsProperties.getAllowedOrigins());

        config.setAllowedMethods(corsProperties.getAllowedMethods());
        config.setMaxAge(corsProperties.getMaxAge());

        config.setAllowedHeaders(Arrays.asList(
                "Authorization",
                "Content-Type",
                "X-Requested-With",
                "Accept",
                "Origin",
                "Access-Control-Request-Method",
                "Access-Control-Request-Headers"
        ));
        config.setExposedHeaders(Arrays.asList(
                "Access-Control-Allow-Origin",
                "Access-Control-Allow-Credentials"
        ));
        config.setAllowCredentials(corsProperties.isAllowCredentials());

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
