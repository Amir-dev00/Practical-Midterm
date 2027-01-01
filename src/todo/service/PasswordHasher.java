package todo.service;

import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordHasher {
    public String hash(String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt) + ":" + encode(password, salt);
    }

    public boolean matches(String password, String stored) {
        String[] parts = stored.split(":", 2);
        String result = encode(password, Base64.getDecoder().decode(parts[0]));
        return MessageDigest.isEqual(Base64.getDecoder().decode(result), Base64.getDecoder().decode(parts[1]));
    }

    private String encode(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 120000, 256);
        try {
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("خطا در هش رمز", e);
        } finally {
            spec.clearPassword();
        }
    }
}
