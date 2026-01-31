package com.codegym.service;

import com.codegym.model.Weather;
import com.codegym.repository.WeatherRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WeatherService {

    private final WeatherRepository repo;

    public WeatherService(WeatherRepository repo) {
        this.repo = repo;
    }

    public Optional<Weather> findByLocation(String location) {
        return repo.findByLocationIgnoreCase(location);
    }
}
