package util;

public class Validation {

    public static boolean isValidAge(int age) {

        return age > 0 && age <= 100;

    }

    public static boolean isValidName(String name) {

        return name != null &&
               !name.trim().isEmpty();

    }

    public static boolean isValidEmail(String email) {

        return email.contains("@")
                && email.contains(".");

    }

}
