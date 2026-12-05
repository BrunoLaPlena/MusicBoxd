package com.musicboxd.controller;

import com.musicboxd.dto.HelloResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/api/hello")
    public HelloResponse hello() {
        return new HelloResponse("Hello from MusicBoxd!", "MusicBoxd");
    }
}