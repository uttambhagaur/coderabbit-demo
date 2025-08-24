package com.example.coderabbit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final GreetingService service;

    public HelloController(GreetingService service) {
        this.service = service;
    }

    @GetMapping("/api/hello")
    public Greeting hello(@RequestParam(defaultValue = "Coderabbit") String name) {
        return new Greeting(service.formatGreeting(name));
    }
}
