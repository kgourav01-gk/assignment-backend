package com.gler.assignment.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.exceptions.UpstreamApiUnreachableException;
import com.gler.assignment.model.ForecastData;
import com.gler.assignment.repository.ForecastRepository;

/**
 * Service responsible for fetching weather forecast data from an upstream API,
 * extracting requested daily metrics (maximum temperature, humidity, wind speed)
 * based on the supplied {@link com.gler.assignment.dto.ForecastRequest}, and
 * persisting the computed daily summary to the {@link com.gler.assignment.repository.ForecastRepository}.
 *
 * <p>Behavior:
 * <ul>
 *   <li>Calls the configured upstream forecast URL to obtain hourly measurements.</li>
 *   <li>Validates payload structure and computes requested maxima for the day.</li>
 *   <li>Translates connectivity issues into {@link com.gler.assignment.exceptions.UpstreamApiUnreachableException}.</li>
 *   <li>Saves the resulting {@link com.gler.assignment.model.ForecastData} via the repository.</li>
 * </ul>
 * </p>
 *
 * Primary method: {@link #fetchAndStoreForecast(com.gler.assignment.dto.ForecastRequest)}
 *
 * @author Gourav Kulkarni
 * @since 1.0
 */

@Service
public class ForecastService {

	private final ForecastRepository forecastRepository;
	private final RestClient restClient;
	private final String forecastUrl;

	public ForecastService(
            ForecastRepository forecastRepository, 
            @Value("${weather.api.forecast-url}") String forecastUrl) {
        this.forecastRepository = forecastRepository;
        this.forecastUrl = forecastUrl;
        this.restClient = RestClient.builder().build();
    }

	public ForecastData fetchAndStoreForecast(ForecastRequest request) {

		Map<String, Object> response;
		try {
			response = restClient.get().uri(forecastUrl).retrieve().body(Map.class);
		} catch (ResourceAccessException ex) {
			throw new UpstreamApiUnreachableException("Connection to the upstream is unreachable", ex);
		} catch (Exception ex) {
			throw new RuntimeException("Unexpected issue when parsing weather data processing metrics", ex);
		}

		if (response == null || !response.containsKey("hourly")) {
			throw new RuntimeException("Empty or malformed payload returned from the upstream provider.");
		}

		Map<String, List<Number>> hourly = (Map<String, List<Number>>) response.get("hourly");

		Double maxTemp = null;
		Double maxHumidity = null;
		Double maxWind = null;

		// Condition-based extractions utilizing native collection iterations
		if (Boolean.TRUE.equals(request.addTemprature()) && hourly.containsKey("temperature_2m")) {
			maxTemp = hourly.get("temperature_2m").stream().mapToDouble(Number::doubleValue).max().orElse(0.0);
		}

		if (Boolean.TRUE.equals(request.addHumidity()) && hourly.containsKey("relative_humidity_2m")) {
			maxHumidity = hourly.get("relative_humidity_2m").stream().mapToDouble(Number::doubleValue).max()
					.orElse(0.0);
		}

		if (Boolean.TRUE.equals(request.addWindSpeed()) && hourly.containsKey("wind_speed_10m")) {
			maxWind = hourly.get("wind_speed_10m").stream().mapToDouble(Number::doubleValue).max().orElse(0.0);
		}

		ForecastData data = new ForecastData(LocalDate.now(), maxTemp, maxHumidity, maxWind);
		return forecastRepository.save(data);
	}
}