import java.util.HashMap;

public class UserManager {
    private HashMap<String, User> users = new HashMap<>();

    public void register(User user) {
        users.put(user.getName(), user);
    }

    public User login(String name, String password) {
        User user = users.get(name);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}