package movieticket;

public enum ScreenType {
    TWO_D("2D"),
    THREE_D("3D"),
    IMAX("IMAX");

    private final String label;

    ScreenType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
