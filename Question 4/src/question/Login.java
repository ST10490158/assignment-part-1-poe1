package question;

public class Login {
    private final String firstName;
    private final String lastName;
    private final String username;
    private final String password;
    private final String internationalCell;
    private boolean loginSuccess;

    public Login(String firstName, String lastName, String username, String password, String internationalCell) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.internationalCell = internationalCell;
    }

    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password == null) return false;
        boolean len = password.length() >= 8;
        boolean upper = password.matches(".*[A-Z].*");
        boolean digit = password.matches(".*\\d.*");
        boolean special = password.matches(".*[^a-zA-Z0-9].*");
        return len && upper && digit && special;
    }

    public boolean checkCellPhoneNumber() {
        return internationalCell != null && internationalCell.matches("^\\+\\d{1,3}\\d{1,10}$");
    }

    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }
        return "Account created successfully.";
    }

    public boolean loginUser(String username, String password) {
        loginSuccess = this.username != null && this.password != null
                && this.username.equals(username) && this.password.equals(password);
        return loginSuccess;
    }

    public String returnLoginStatus() {
        return loginSuccess
                ? "Welcome " + firstName + ", " + lastName + " it is great to see you."
                : "Username or password incorrect, please try again.";
    }

    public String passwordStatus() {
        return checkPasswordComplexity()
                ? "Password successfully captured."
                : "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
    }

    public String cellStatus() {
        return checkCellPhoneNumber()
                ? "Cell number successfully captured."
                : "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
    }
}

