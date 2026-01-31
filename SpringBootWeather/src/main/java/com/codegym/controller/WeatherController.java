package com.codegym.controller;

import com.codegym.model.Weather;
import com.codegym.service.WeatherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final AuthenticationManager authenticationManager;
    private final WeatherService weatherService;

    public WeatherController(AuthenticationManager authenticationManager, WeatherService weatherService) {
        this.authenticationManager = authenticationManager;
        this.weatherService = weatherService;
    }

    @GetMapping("/{username}/{password}/{location}")
    public ResponseEntity<?> getWeather(
            @PathVariable String username,
            @PathVariable String password,
            @PathVariable String location) {

        // 1. Xác thực user
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Authentication failed: Bad credentials");
        }

        // 2. Lấy dữ liệu thời tiết
        Optional<Weather> w = weatherService.findByLocation(location);

        if (w.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Location not found: " + location);
        }

        return ResponseEntity.ok(w.get());
    }

}
