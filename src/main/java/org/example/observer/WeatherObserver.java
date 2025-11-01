package org.example.observer;

import org.example.WeatherData;

public interface WeatherObserver {
    void update(WeatherData data);
}
