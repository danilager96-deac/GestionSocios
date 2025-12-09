package util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;

public class SecurityUtil {
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            Formatter f = new Formatter();
            for (byte b : hash) f.format("%02x", b);
            String res = f.toString();
            f.close();
            return res;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean verifyPassword(String plain, String hashed) {
        return hashPassword(plain).equalsIgnoreCase(hashed);
    }
}
