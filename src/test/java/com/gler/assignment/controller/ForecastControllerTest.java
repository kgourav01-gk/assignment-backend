package com.gler.assignment.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.exceptions.GlobalExceptionHandler;
import com.gler.assignment.exceptions.UpstreamApiUnreachableException;
import com.gler.assignment.service.ForecastService;

@WebMvcTest(ForcastController.class)
@Import(GlobalExceptionHandler.class)
class ForcastControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ForecastService forecastService;

    @Test
    void whenMissingParameter_thenReturn4BadRequest() throws Exception {
        // String request missing parameters
        String invalidJson = "{\"addTemprature\": true}"; 

        mockMvc.perform(post("/forcast")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"));
    }

    @Test
    void whenUpstreamFails_thenReturn502GatewayError() throws Exception {
        ForecastRequest validReq = new ForecastRequest(true, true, true);
        
        when(forecastService.fetchAndStoreForecast(any(ForecastRequest.class)))
            .thenThrow(new UpstreamApiUnreachableException("Connection to the upstream is unreachable", null));

        mockMvc.perform(post("/forcast")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validReq)))
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.status").value(502))
                .andExpect(jsonPath("$.error").value("Upstream API Unreachable"))
                .andExpect(jsonPath("$.message").value("Connection to the upstream is unreachable"));
    }
}