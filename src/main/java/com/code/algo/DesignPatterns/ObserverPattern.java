package com.code.algo.DesignPatterns;

import java.util.ArrayList;
import java.util.List;

// Subject
class WeatherStation {
    private List<WeatherObserver> observers = new ArrayList<>();
    private float temperature;

    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers();
    }

    private void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature);
        }
    }
}

// Observer Interface
interface WeatherObserver {
    void update(float temperature);
}

// Concrete Observers
class PhoneDisplay implements WeatherObserver {
    @Override
    public void update(float temperature) {
        System.out.println("[Phone] Temperature updated: " + temperature);
    }
}

class TVDisplay implements WeatherObserver {
    @Override
    public void update(float temperature) {
        System.out.println("[TV] Weather alert: " + temperature + "°C");
    }
}

// Demo
public class ObserverPattern {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        station.addObserver(new PhoneDisplay());
        station.addObserver(new TVDisplay());

        station.setTemperature(25.5f); // Notifica todos os dispositivos
    }
}