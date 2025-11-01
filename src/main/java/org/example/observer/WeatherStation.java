package org.example.observer;

import org.example.WeatherData;
import org.example.strategy.UpdateStrategy;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherSubject{
    private List<WeatherObserver> observers = new ArrayList<>();
    private UpdateStrategy strategy;

    public void setStrategy(UpdateStrategy strategy) {
        this.strategy = strategy;
    }
    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    public void fetchWeather(String city){
        if(strategy == null) {
            return;
        }
        WeatherData data = strategy.fetch(city);
        notifyObservers(data);
    }

    public void notifyObservers(WeatherData data) {
        for (WeatherObserver observer : observers) {
            observer.update(data);
        }
    }

}
