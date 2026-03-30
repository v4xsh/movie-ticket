package movieticket;

public class Screen {
    private final String screenId;
    private final ScreenType screenType;
    private final int basePrice;

    public Screen(String screenId, ScreenType screenType, int basePrice) {
        this.screenId = screenId;
        this.screenType = screenType;
        this.basePrice = basePrice;
    }

    public String getScreenId() {
        return screenId;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public int getBasePrice() {
        return basePrice;
    }
}
