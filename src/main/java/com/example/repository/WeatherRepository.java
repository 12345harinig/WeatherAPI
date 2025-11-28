package com.example.repository;

import com.example.model.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WeatherRepository extends JpaRepository<Weather, Long> {

    List<Weather> findByDate(String date);

    List<Weather> findByDateContaining(String month);  // e.g. "2025-07"
}
