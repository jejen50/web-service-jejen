package com.example.web_jejen;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    private String CURRENT_NAME = "einstein";

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, I'm Exel";
    }

    @GetMapping("/myname")
    public String getName(@RequestParam String name) {
        return "Hello, I'm " + name;
    }

    @PostMapping("/myname")
    public String createName(@RequestBody String name) {
        this.CURRENT_NAME = name;
        return "Hello, I'm " + name;
    }
}
