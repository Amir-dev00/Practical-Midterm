package todo;

import todo.model.User;
import todo.repository.*;
import todo.service.*;
import java.util.Optional;

public class RepositoryContractTest {
    public static void main(String[] args) {
        UserRepository memory = new MemoryUserRepository();
        if (memory.findByUsername("missing").isPresent()) throw new AssertionError();
        UserRepository failing = new UserRepository() {
            public Optional<User> findByUsername(String username) {
                throw new DataAccessException("خطا در دسترسی به داده", new IllegalStateException());
            }

            public User add(String username, String hash) {
                throw new DataAccessException("خطا در دسترسی به داده", new IllegalStateException());
            }
        };
        var auth = new AuthService(failing, new PasswordHasher());
        try {
            auth.login("missing", "12345678");
            throw new AssertionError();
        } catch (DataAccessException e) {
            if (auth.isLoggedIn()) throw new AssertionError();
            System.out.println("Empty result and data access failure are distinct: PASS");
        }
    }
}
