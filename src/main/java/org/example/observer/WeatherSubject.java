package org.example.observer;

import org.example.WeatherData;

interface WeatherSubject {
    void addObserver(WeatherObserver observer);
    void notifyObservers(WeatherData data);
}
