package todo.service;

import todo.model.User;
import todo.repository.MemoryUserRepository;

public class AuthService {
    private final MemoryUserRepository users;
    private final PasswordHasher hasher;
    private User current;

    public AuthService(MemoryUserRepository users, PasswordHasher hasher) {
        this.users = users;
        this.hasher = hasher;
    }

    public void register(String username, String password) {
        username = username == null ? "" : username.strip();
        if (username.isEmpty() || password == null || password.isBlank())
            throw new IllegalArgumentException("نام کاربری و رمز عبور الزامی است");
        if (password.codePointCount(0, password.length()) < 8)
            throw new IllegalArgumentException("رمز عبور باید حداقل ۸ نویسه باشد");
        if (users.findByUsername(username).isPresent())
            throw new IllegalArgumentException("نام کاربری تکراری است");
        users.add(username, hasher.hash(password));
    }

    public void login(String username, String password) {
        if (isLoggedIn()) throw new IllegalStateException("ابتدا خارج شوید");
        User user = users.findByUsername(username == null ? "" : username.strip()).orElse(null);
        if (user == null || password == null || !hasher.matches(password, user.passwordHash()))
            throw new IllegalArgumentException("نام کاربری یا رمز عبور اشتباه است");
        current = user;
    }

    public void logout() {
        requireUserId();
        current = null;
    }

    public boolean isLoggedIn() {
        return current != null;
    }

    public int requireUserId() {
        if (!isLoggedIn()) throw new IllegalStateException("ابتدا وارد حساب شوید");
        return current.id();
    }
}
