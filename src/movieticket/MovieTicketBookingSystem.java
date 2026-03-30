package movieticket;

import java.util.HashMap;
import java.util.Map;

public class MovieTicketBookingSystem {
    private final Map<String, City> cities;

    public MovieTicketBookingSystem() {
        this.cities = new HashMap<>();
    }

    public Map<String, City> getCities() {
        return cities;
    }

    public void addCity(City city) {
        cities.put(city.getCityName(), city);
    }
}
