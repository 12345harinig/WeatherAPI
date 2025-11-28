package com.example.service;

import com.example.model.Weather;
import com.example.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;

@Component
public class WeatherDataLoader implements CommandLineRunner {

    @Autowired
    private WeatherRepository repository;

    @Override
    public void run(String... args) {
        System.out.println("✅ Starting CSV Data Load...");

        String csvFile = "E:/securin/ASS-2/WeatherAPI/testset.csv";
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");

                if (d.length < 12) continue; // Skip bad rows

                Weather w = new Weather();
                w.setDatetimeUtc(d[0]); // datetime_utc
                w.setCondition(d[1]);  // _conds
                w.setHumidity(Integer.parseInt(d[6])); // _hum
                w.setPressure(Double.parseDouble(d[8])); // _pressurem
                w.setTemperature(Double.parseDouble(d[11])); // _tempm

                repository.save(w);
            }

            System.out.println("✅ Weather Data Loaded Successfully!");

        } catch (Exception e) {
            System.out.println("❌ ERROR Loading Data: " + e.getMessage());
        }
    }
}
