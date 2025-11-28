package com.example.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    /**
     * Defines and provides a RestTemplate bean to the Spring application context.
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}