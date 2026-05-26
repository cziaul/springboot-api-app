package com.titanamericas.test;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CustomerController {
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/customers/{id}")
    public Map<String, Object> getCustomer(@PathVariable int id) {
        return Map.of("id", id, "name", "Test Customer");
    }
}