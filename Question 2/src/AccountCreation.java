import java.util.Scanner;

public class AccountCreation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String firstName = captureNonEmpty(scanner, "Enter your first name: ");
        String lastName  = captureNonEmpty(scanner, "Enter your last name: ");
        String username  = captureUsername(scanner);
        String password  = capturePassword(scanner);
        String saCell    = captureLocalSACell(scanner);
        String intlCell  = captureInternationalCell(scanner);

        System.out.println("Account created successfully.");

        login(scanner, username, password, firstName, lastName);

        scanner.close();
    }

    private static String captureNonEmpty(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        if (!s.isEmpty()) return s;
        System.out.println("Input cannot be empty. Please try again.");
        return captureNonEmpty(scanner, prompt);
    }

    private static String captureUsername(Scanner scanner) {
        System.out.print("Enter a username: ");
        String username = scanner.nextLine();
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured.");
            return username;
        }
        System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
        return captureUsername(scanner);
    }

    private static String capturePassword(Scanner scanner) {
        System.out.print("Enter a password: ");
        String password = scanner.nextLine();
        boolean longEnough = password.length() >= 8;
        boolean hasUpper   = password.matches(".*[A-Z].*");
        boolean hasNumber  = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        if (longEnough && hasUpper && hasNumber && hasSpecial) {
            System.out.println("Password successfully captured.");
            return password;
        }
        System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        return capturePassword(scanner);
    }

    private static String captureLocalSACell(Scanner scanner) {
        System.out.print("Enter a South African cellphone number (e.g., 0821234567): ");
        String cell = scanner.nextLine();
        if (cell.matches("0\\d{9}")) {
            System.out.println("Cellphone number successfully captured.");
            return cell;
        }
        System.out.println("Cellphone number is not correctly formatted; please ensure that it starts with 0 and is 10 digits long.");
        return captureLocalSACell(scanner);
    }

    private static String captureInternationalCell(Scanner scanner) {
        System.out.print("Enter an international-format cellphone number (e.g., +27821234567): ");
        String input = scanner.nextLine();
        if (input.matches("^\\+\\d{1,3}\\d{1,10}$")) {
            System.out.println("Cell phone number successfully added.");
            return input;
        }
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        return captureInternationalCell(scanner);
    }

    private static void login(Scanner scanner, String savedUsername, String savedPassword,
                              String firstName, String lastName) {
        System.out.print("Login - enter username: ");
        String u = scanner.nextLine();
        System.out.print("Login - enter password: ");
        String p = scanner.nextLine();
        if (u.equals(savedUsername) && p.equals(savedPassword)) {
            System.out.println("Welcome " + firstName + ", " + lastName + " it is great to see you again.");
            return;
        }
        System.out.println("Username or password incorrect, please try again.");
        login(scanner, savedUsername, savedPassword, firstName, lastName);
    }
}
