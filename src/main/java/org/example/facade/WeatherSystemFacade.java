package org.example.facade;

import org.example.factory.StrategyFactory;
import org.example.observer.WeatherStation;
import org.example.strategy.UpdateStrategy;

public class WeatherSystemFacade {
private WeatherStation station;
private StrategyFactory factory;

public WeatherSystemFacade(WeatherStation station, StrategyFactory factory) {
    this.station = station;
    this.factory = factory;
}

public void updateWeather(String city, String type) {
    UpdateStrategy strategy = factory.getUpdateStrategy(type);
    if (strategy == null) {
        System.out.println("Unknown strategy type: " + type);
        return;
    }
    station.setStrategy(strategy);
    station.fetchWeather(city);
}
}
