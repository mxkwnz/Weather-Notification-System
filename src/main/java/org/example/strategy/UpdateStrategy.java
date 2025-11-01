package org.example.strategy;

import org.example.WeatherData;

public interface UpdateStrategy {
    WeatherData fetch(String city);
}
