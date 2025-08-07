package student.form.util;

public class Validator 
{
    public static boolean isValidEmail(String email) {
        return email.matches("^\\S+@\\S+\\.\\S+$");
    }

    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    
}
