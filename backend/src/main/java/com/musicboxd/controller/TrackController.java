package com.musicboxd.controller;

import com.musicboxd.dto.TrackResponse;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tracks")
public class TrackController {
    
    @GetMapping 
    public List<TrackResponse> searchTracks(@RequestParam String query) {
        return List.of(); // Placeholder return statement
    }
}