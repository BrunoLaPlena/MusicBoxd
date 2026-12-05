package com.musicboxd.service;

import org.springframework.stereotype.Service;

@Service
public class ApplicationInfoService {

    public String getApplicationName() {
        return "MusicBoxd";
    }
}