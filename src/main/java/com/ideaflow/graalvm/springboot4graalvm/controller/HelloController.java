package com.ideaflow.graalvm.springboot4graalvm.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {
//http://localhost:7860/api/hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot 4!";
    }

    @GetMapping("/hello/name")
    public String helloWithName(@RequestParam(required = false, defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/hello/json")
    public ResponseEntity<Map<String, Object>> helloJson() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello, Spring Boot 4!");
        response.put("timestamp", LocalDateTime.now());
        response.put("version", "1.0");
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/hello")
    public ResponseEntity<Map<String, String>> helloPost(@RequestBody Map<String, String> payload) {
        String name = payload.getOrDefault("name", "World");
        String message = "Hello, " + name + "!";

        Map<String, String> response = new HashMap<>();
        response.put("message", message);
        response.put("receivedAt", LocalDateTime.now().toString());

        return ResponseEntity.ok(response);
    }
}