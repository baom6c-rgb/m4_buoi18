package com.codegym.model;

import jakarta.persistence.*;

@Entity
@Table(name = "weather")
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String location; // ex: hanoi, danang, hochiminh

    @Column(columnDefinition = "TEXT")
    private String description;

    private Double temperature;

    public Weather() {}

    public Weather(String location, String description, Double temperature) {
        this.location = location;
        this.description = description;
        this.temperature = temperature;
    }

    // getters & setters

    public Long getId() {
        return id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }
}
