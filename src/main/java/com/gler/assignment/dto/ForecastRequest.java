package com.gler.assignment.dto;

import jakarta.validation.constraints.NotNull;

public record ForecastRequest(
    @NotNull(message = "addTemprature parameter is mandatory.")
    Boolean addTemprature,
    
    @NotNull(message = "addHumidity parameter is mandatory.")
    Boolean addHumidity,
    
    @NotNull(message = "addWindSpeed parameter is mandatory.")
    Boolean addWindSpeed
) {}