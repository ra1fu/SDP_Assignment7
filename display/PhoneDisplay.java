package display;

import interfaces.Observer;

public class PhoneDisplay implements Observer {
    @Override
    public void update(String weather) {
        System.out.println("Phone Display: Weather updated — " + weather);
    }
}
