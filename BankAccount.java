import java.util.*;

public class BankAccount {

    private static final Map<String, User> users = new HashMap<>();

    // Pre-created demo accounts
    static {
        users.put("demouser1", new User("demouser1", 1234, 1000.0));
        users.put("demouser2", new User("demouser2", 5678, 2000.0));
    }

    // Authenticate user
    public static User authenticate(String userId, int pin) {
        User user = users.get(userId);
        if (user != null && user.validatePin(pin)) {
            return user;
        }
        return null;
    }

    // Optional: get user directly
    public static User getUser(String userId) {
        return users.get(userId);
    }
}
