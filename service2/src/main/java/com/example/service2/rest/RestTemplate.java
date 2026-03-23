package com.example.service2.rest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RestTemplate {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}