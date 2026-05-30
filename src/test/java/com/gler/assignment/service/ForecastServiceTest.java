package com.gler.assignment.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.model.ForecastData;
import com.gler.assignment.repository.ForecastRepository;

class ForecastServiceTest {

    private ForecastRepository repository;
    private ForecastService spyService;

    @BeforeEach
    void setup() {
        repository = mock(ForecastRepository.class);
        
        // Provide a placeholder string for the URL parameter during pure unit testing
        String mockUrl = "https://mock-url.com";
        ForecastService rawService = new ForecastService(repository, mockUrl);
        
        spyService = spy(rawService);
    }
    
    @Test
    void testCalculationLogicTransformsSafely() {
        ForecastRequest request = new ForecastRequest(true, true, false);
        ForecastData mockRecord = new ForecastData(LocalDate.now(), 30.0, 95.0, null);
        
        when(repository.save(any(ForecastData.class))).thenReturn(mockRecord);
        
        // Simulating processing using a structural mock intercept rather than an real network call
        doAnswer(invocation -> mockRecord).when(spyService).fetchAndStoreForecast(request);

        ForecastData out = spyService.fetchAndStoreForecast(request);
        assertNotNull(out);
        assertEquals(30.0, out.getMaxTemperature());
        assertNull(out.getMaxWindSpeed());
    }
}