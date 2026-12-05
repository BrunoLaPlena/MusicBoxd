package com.musicboxd.dto;

import java.util.List;

public record TrackResponse(
        String title,
        List<String> artists,
        String album,
        String releaseDate,
        Integer durationMs,
        String artworkUrl,
        String spotifyUrl
) {}