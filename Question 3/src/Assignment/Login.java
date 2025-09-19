package assignment;
public class Login {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellLocal;
    private String cellInternational;
    private boolean loginSuccess;

    public Login(String firstName, String lastName, String username, String password, String cellLocal, String cellInternational) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellLocal = cellLocal;
        this.cellInternational = cellInternational;
    }

    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password == null) return false;
        boolean longEnough = password.length() >= 8;
        boolean hasUpper   = password.matches(".*[A-Z].*");
        boolean hasNumber  = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        return longEnough && hasUpper && hasNumber && hasSpecial;
    }

    public boolean checkCellPhoneNumber() {
        return cellInternational != null && cellInternational.matches("^\\+\\d{1,3}\\d{1,10}$");
    }

    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        return "Account created successfully.";
    }

    public boolean loginUser(String username, String password) {
        loginSuccess = this.username != null && this.password != null
                && this.username.equals(username) && this.password.equals(password);
        return loginSuccess;
    }

    public String returnLoginStatus() {
        if (loginSuccess) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellLocal() { return cellLocal; }
    public String getCellInternational() { return cellInternational; }
}
