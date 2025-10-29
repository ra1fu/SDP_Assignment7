package model;

import interfaces.Observer;
import interfaces.Subject;
import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String weather;

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update(weather);
        }
    }

    public void setWeather(String newWeather) {
        this.weather = newWeather;
        System.out.println("\n[WeatherStation] Weather changed to: " + newWeather);
        notifyObservers();
    }
}
