package com.gler.assignment.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import com.gler.assignment.exceptions.GlobalExceptionHandler;
import com.gler.assignment.service.TextReplaceService;

@WebMvcTest(TextReplaceController.class)
@Import({TextReplaceService.class, GlobalExceptionHandler.class})
class TextReplaceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String ENDPOINT = "/api/assignments/replace";

    @Test
    @DisplayName("GET /api/assignments/replace - Status 200 with transformed text")
    void apiValidStringReturnOk() throws Exception {
        mockMvc.perform(get(ENDPOINT).param("text", "elephant"))
                .andExpect(status().isOk())
                .andExpect(content().string("*lephan$"));
    }

    @Test
    @DisplayName("GET /api/assignments/replace - Status 200 with empty body for length = 2")
    void apiLengthTwoReturnOkWithEmptyBody() throws Exception {
        mockMvc.perform(get(ENDPOINT).param("text", "xy"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }

    @Test
    @DisplayName("GET /api/assignments/replace - Status 400 caught by Advice for string length < 2")
    void apiLengthLessThanTwoReturnBadRequest() throws Exception {
        mockMvc.perform(get(ENDPOINT).param("text", "x"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Text length must be at least 2 characters."));
    }

    @Test
    @DisplayName("GET /api/assignments/replace - Status 400 caught by Advice when parameter is missing entirely")
    void apiMissingParamReturnBadRequest() throws Exception {
        mockMvc.perform(get(ENDPOINT))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Query parameter 'text' is missing."));
    }
}
