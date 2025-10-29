import interfaces.Observer;
import model.WeatherStation;
import display.PhoneDisplay;
import display.TVDisplay;

public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Observer phone = new PhoneDisplay();
        Observer tv = new TVDisplay();

        station.addObserver(phone);
        station.addObserver(tv);

        station.setWeather("Sunny");
        station.setWeather("Rainy");

        station.removeObserver(tv);
        station.setWeather("Windy");
    }
}