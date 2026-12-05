package com.musicboxd.controller;

import com.musicboxd.dto.HelloResponse;
import com.musicboxd.service.ApplicationInfoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final ApplicationInfoService applicationInfoService;

    public HelloController(ApplicationInfoService applicationInfoService) {
        this.applicationInfoService = applicationInfoService;
    }

    @GetMapping("/api/hello")
    public HelloResponse hello() {
        return new HelloResponse("Hello from MusicBoxd!", applicationInfoService.getApplicationName());
    }
}