package com.example.pwc2026.controller.test;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ping")

public class PostTestController {

    @PostMapping
    public String ping(@RequestBody String body) {
        return "OK";
    }
}
