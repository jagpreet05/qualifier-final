package com.qualifier.bfhl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

/**
 * Main Spring Boot Application for BFHL API
 * Qualifier 1 - Production Ready REST API
 * Configured for Docker deployment on Render
 */
@SpringBootApplication
public class BfhlApplication {

    public static void main(String[] args) {
        SpringApplication.run(BfhlApplication.class, args);
    }

    /**
     * RestClient bean for making HTTP requests to external APIs
     */
    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }
}
