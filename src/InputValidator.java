/**
 * Utility class containing validation methods for user input.
 */
public class InputValidator {

    public static boolean isValidId(String id, EmployeeService service) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Error: Employee ID cannot be empty.");
            return false;
        }
        if (service.isIdExists(id)) {
            System.out.println("Error: Employee ID already exists. Must be unique.");
            return false;
        }
        return true;
    }

    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return false;
        }
        return true;
    }

    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Error: Email cannot be empty.");
            return false;
        }
        if (!email.contains("@") || !email.contains(".")) {
            System.out.println("Error: Email must contain '@' and '.'.");
            return false;
        }
        return true;
    }

    public static boolean isValidJoiningDate(String joiningDate) {
        if (joiningDate == null || joiningDate.trim().isEmpty()) {
            System.out.println("Error: Joining Date cannot be empty.");
            return false;
        }
        return true;
    }
}
