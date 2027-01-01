package todo.repository;

import todo.model.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    User add(String username, String hash);
}
