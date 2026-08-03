package util;

public class PasswordUtil {

    public static boolean verifyPassword(String inputPassword, String storedPassword) {
        if (inputPassword == null || storedPassword == null) {
            return false;
        }
        return storedPassword.equals(inputPassword);
    }
}