package movieticket;

public class TheatreDetails {
    private final String name;
    private final String address;
    private final String description;

    public TheatreDetails(String name, String address, String description) {
        this.name = name;
        this.address = address;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getDescription() {
        return description;
    }
}
