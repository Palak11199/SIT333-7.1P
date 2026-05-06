package web.service;

public class RegistrationService {

    public static boolean register(String fName, String lName, String email, String dob) {

        // Null check
        if (fName == null || lName == null || email == null || dob == null) {
            return false;
        }

        // Empty check
        if (fName.trim().isEmpty() || lName.trim().isEmpty() ||
            email.trim().isEmpty() || dob.trim().isEmpty()) {
            return false;
        }

        // Name validation
        if (fName.length() < 2 || lName.length() < 2) {
            return false;
        }

        // Email validation
        if (!email.contains("@") || !email.contains(".")) {
            return false;
        }

        // DOB format
        if (!dob.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }

        // SUCCESS
        return true;
    }
}