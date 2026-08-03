package util;

public class InputValidator {

    public static boolean isValidUsername(String username) {
        return username != null && !username.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains("gmail.com");
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.matches("\\d{6}");
    }
}