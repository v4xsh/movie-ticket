package movieticket;

public class User {
    private final String userId;
    private final UserType userType;
    private final String username;

    public User(String userId, UserType userType, String username) {
        this.userId = userId;
        this.userType = userType;
        this.username = username;
    }

    public String getUserId() {
        return userId;
    }

    public UserType getUserType() {
        return userType;
    }

    public String getUsername() {
        return username;
    }

    public boolean login() {
        System.out.println("User logged in: " + username);
        return true;
    }
}
