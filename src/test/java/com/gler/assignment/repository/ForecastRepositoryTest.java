package com.gler.assignment.repository;

import java.time.LocalDate;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.gler.assignment.model.ForecastData;

@DataJpaTest
class ForecastRepositoryTest {

    @Autowired
    private ForecastRepository forecastRepository;

    @Test
    void testSaveAndFindForecast() {
        LocalDate today = LocalDate.now();
        ForecastData sample = new ForecastData(today, 25.4, 80.0, 15.2);

        ForecastData saved = forecastRepository.save(sample);
        Optional<ForecastData> found = forecastRepository.findById(today);

        assertTrue(found.isPresent());
        assertEquals(saved.getMaxTemperature(), found.get().getMaxTemperature());
        assertEquals(80.0, found.get().getMaxHumidity());
    }
}