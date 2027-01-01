package todo.repository;

import todo.model.User;
import java.util.*;

public class MemoryUserRepository implements UserRepository {
    private final Map<Integer, User> users = new LinkedHashMap<>();
    private int nextId = 1;

    public Optional<User> findByUsername(String username) {
        return users.values().stream().filter(u -> u.username().equals(username)).findFirst();
    }

    public User add(String username, String hash) {
        User user = new User(nextId++, username, hash);
        users.put(user.id(), user);
        return user;
    }
}
