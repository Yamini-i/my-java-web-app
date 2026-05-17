package com.example.mywebapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(
            @RequestParam(defaultValue = "World") String name) {
        return "Hello " + name + "! This is your first Java web app.";
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to the home page!";
    }
}