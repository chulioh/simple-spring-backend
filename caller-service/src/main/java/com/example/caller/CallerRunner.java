package com.example.caller;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@Component
public class CallerRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;
    private final String backendUrl;

    public CallerRunner(RestTemplate restTemplate, @Value("${backend.url:http://localhost:8080}") String backendUrl) {
        this.restTemplate = restTemplate;
        this.backendUrl = backendUrl;
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            var response = restTemplate.getForObject(backendUrl + "/hello", String.class);
            System.out.println("Response from backend: " + response);
        } catch (Exception e) {
            System.err.println("Failed to call backend: " + e.getMessage());
        }
    }
}
