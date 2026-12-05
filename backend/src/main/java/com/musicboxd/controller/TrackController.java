package com.musicboxd.controller;

import com.musicboxd.dto.TrackResponse;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/tracks")
@Validated
public class TrackController {
    
    @GetMapping
    public List<TrackResponse> searchTracks(
        @RequestParam(value = "query")
        @NotBlank
        @Size(min = 2, max = 100)
        String query
    ) {
        return List.of(); // Placeholder return statement
    }
}
