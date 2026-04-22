package web.service;

/**
 * Business logic to handle login functions.
 */
public class LoginService {

    public static boolean login(String username, String password, String dob) {

        // Null check
        if (username == null || password == null || dob == null) {
            return false;
        }

        // Empty check
        if (username.trim().isEmpty() || password.trim().isEmpty() || dob.trim().isEmpty()) {
            return false;
        }

        // Length validation
        if (username.length() < 3 || password.length() < 5) {
            return false;
        }

        // Date format check (yyyy-mm-dd)
        if (!dob.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }

        // Valid credentials
        if (username.equals("palak") 
            && password.equals("palak_pass") 
            && dob.equals("1990-01-01")) {
            return true;
        }

        return false;
    }
}
