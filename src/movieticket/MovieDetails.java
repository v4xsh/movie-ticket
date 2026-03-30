package movieticket;

public class MovieDetails {
    private final String name;
    private final String rating;
    private final String description;
    private final String language;
    private final String duration;

    public MovieDetails(String name, String rating, String description, String language, String duration) {
        this.name = name;
        this.rating = rating;
        this.description = description;
        this.language = language;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getRating() {
        return rating;
    }

    public String getDescription() {
        return description;
    }

    public String getLanguage() {
        return language;
    }

    public String getDuration() {
        return duration;
    }
}
