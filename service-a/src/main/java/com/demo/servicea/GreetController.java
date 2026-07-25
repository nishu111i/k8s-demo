package com.demo.servicea;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class GreetController {

    private final RestTemplate restTemplate;

    @Value("${service.b.url}")
    private String serviceBUrl;

    public GreetController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/api/greet")
    public String greet() {
        String responseFromB = restTemplate.getForObject(serviceBUrl, String.class);
        return "Hello from Service A, and " + responseFromB;
    }
}
