
package com.musicboxd.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TrackController.class)
class TrackControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void searchTracksShouldReturnEmptyList() throws Exception {
        mockMvc.perform(get("/api/tracks").param("query", "radiohead"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void searchTracksShouldRejectQueryShorterThanTwoCharacters() throws Exception {
        mockMvc.perform(get("/api/tracks").param("query", "a"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detail")
                        .value("One or more request parameters are invalid."));
    }

    @Test
    void searchTracksShouldRejectBlankQuery() throws Exception {
        mockMvc.perform(get("/api/tracks").param("query", "   "))
                .andExpect(status().isBadRequest());
    }

    @Test
    void searchTracksShouldAcceptQueryWithExactlyTwoCharacters() throws Exception {
        mockMvc.perform(get("/api/tracks").param("query", "ab"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void searchTracksShouldAcceptQueryWithExactlyOneHundredCharacters() throws Exception {
        String query = "a".repeat(100);

        mockMvc.perform(get("/api/tracks").param("query", query))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void searchTracksShouldRejectQueryLongerThanOneHundredCharacters() throws Exception {
        String query = "a".repeat(101);

        mockMvc.perform(get("/api/tracks").param("query", query))
                .andExpect(status().isBadRequest());
    }

    @Test
    void searchTracksShouldRejectMissingQuery() throws Exception {
        mockMvc.perform(get("/api/tracks"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value("Bad Request"))
                .andExpect(jsonPath("$.detail")
                        .value("A required request parameter is missing: query"));
    }
}
