package users;

import java.util.ArrayList;
import util.InputValidator;
import util.PasswordUtil;

public abstract class User {

    private static int counterid = 1000;
    public static ArrayList<User> userList = new ArrayList<>();

    private String UserID;
    private String Username;
    private String Password;
    private String Email;

    public User(String Username, String Password, String Email) {
        this.UserID = String.valueOf(counterid++);
        setUsername(Username);
        setPassword(Password);
        setEmail(Email);
        userList.add(this);
    }

    public User(String UserID, String Username, String Password, String Email) {
        this.UserID = UserID;
        setUsername(Username);
        setPassword(Password);
        setEmail(Email);
        userList.add(this); // Added so Admin is tracked as well
    }

    public String getUserID() {
        return UserID;
    }

    public String getUsername() {
        return Username;
    }

    public boolean setUsername(String Username) {
        if (InputValidator.isValidUsername(Username)) {
            this.Username = Username;
            return true;
        } else {
            System.out.println("Username cannot be empty.");
            return false;
        }
    }

    public String getEmail() {
        return Email;
    }

    public boolean setEmail(String Email) {
        if (InputValidator.isValidEmail(Email)) {
            this.Email = Email;
            return true;
        } else {
            System.out.println("Invalid email. Email must contain '@' and 'gmail.com'.");
            return false;
        }
    }

    public String getPassword() {
        return Password;
    }

    public boolean setPassword(String Password) {
        if (InputValidator.isValidPassword(Password)) {
            this.Password = Password;
            return true;
        } else {
            System.out.println("Password must be exactly 6 digits number.");
            return false;
        }
    }

    public boolean authenticate(String inputPassword) {
        return PasswordUtil.verifyPassword(inputPassword, Password);
    }

    public abstract void showDashboard();
}