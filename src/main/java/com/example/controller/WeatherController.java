package com.example.controller;

import com.example.model.Weather;
import com.example.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherRepository repository;

    @GetMapping("/all")
    public List<Weather> getAllWeatherData() {
        return repository.findAll();
    }@GetMapping("/")
    public String home() {
        return "✅ Weather API is Running!";
    }


    @GetMapping("/{id}")
    public Weather getWeatherById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
}
