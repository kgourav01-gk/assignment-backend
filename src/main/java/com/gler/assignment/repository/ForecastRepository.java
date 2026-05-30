package com.gler.assignment.repository;


import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gler.assignment.model.ForecastData;

@Repository
public interface ForecastRepository extends JpaRepository<ForecastData, LocalDate> {
}
