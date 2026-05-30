package com.gler.assignment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.model.ForecastData;
import com.gler.assignment.service.ForecastService;

import jakarta.validation.Valid;

/**
 * REST controller that exposes a POST endpoint at "/forcast" to accept a
 * {@link com.gler.assignment.dto.ForecastRequest} and return/persist a
 * {@link com.gler.assignment.model.ForecastData} summary by delegating to
 * {@link com.gler.assignment.service.ForecastService}.
 *
 * Primary endpoint: POST /forcast -> {@link #getForecastSummary(com.gler.assignment.dto.ForecastRequest)}
 *
 * @author Gourav Kulkarni
 */


@RestController
@RequestMapping("/forcast")
@CrossOrigin(origins = "*")
public class ForcastController {

    private final ForecastService forecastService;

    public ForcastController(ForecastService forecastService) {
        this.forecastService = forecastService;
    }

    @PostMapping
    public ResponseEntity<ForecastData> getForecastSummary(@Valid @RequestBody ForecastRequest request) {
        ForecastData savedDetails = forecastService.fetchAndStoreForecast(request);
        return ResponseEntity.ok(savedDetails);
    }
}