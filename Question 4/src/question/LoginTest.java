package question;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    void usernameCorrect_thenWelcomeMessage() {
        Login login = new Login("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Account created successfully.", login.registerUser());
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
        assertEquals("Welcome Kyle, Smith it is great to see you.", login.returnLoginStatus());
    }

    @Test
    void usernameIncorrect_message() {
        Login login = new Login("Kyle", "Smith", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.", login.registerUser());
        assertFalse(login.checkUserName());
    }

    @Test
    void passwordMeetsComplexity_trueAndMessage() {
        Login login = new Login("A", "B", "a_bc1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkPasswordComplexity());
        assertEquals("Password successfully captured.", login.passwordStatus());
    }

    @Test
    void passwordNotComplex_falseAndMessage() {
        Login login = new Login("A", "B", "a_bc1", "password", "+27838968976");
        assertFalse(login.checkPasswordComplexity());
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", login.passwordStatus());
    }

    @Test
    void cellCorrect_trueAndMessage() {
        Login login = new Login("A", "B", "a_bc1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkCellPhoneNumber());
        assertEquals("Cell number successfully captured.", login.cellStatus());
    }

    @Test
    void cellIncorrect_falseAndMessage() {
        Login login = new Login("A", "B", "a_bc1", "Ch&&sec@ke99!", "08966553");
        assertFalse(login.checkCellPhoneNumber());
        assertEquals("Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.", login.cellStatus());
    }
}
