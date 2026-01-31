package com.codegym.repository;

import com.codegym.model.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WeatherRepository extends JpaRepository<Weather, Long> {
    Optional<Weather> findByLocationIgnoreCase(String location);
}
