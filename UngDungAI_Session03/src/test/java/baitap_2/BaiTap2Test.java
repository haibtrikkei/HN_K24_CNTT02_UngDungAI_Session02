package baitap_2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaiTap2Test {

    private static final String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern emailPattern = Pattern.compile(emailRegex);

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        String trimmed = email.trim();

        if (trimmed.isEmpty()) {
            return false;
        }

        if (!email.equals(trimmed)) {
            return false;
        }

        if (trimmed.contains(" ")) {
            return false;
        }

        Matcher m = emailPattern.matcher(trimmed);
        return m.matches();
    }

    @Test
    public void testValidEmail1() {
        assertTrue(isValidEmail("nguyenvana@gmail.com"));
    }

    @Test
    public void testValidEmail2() {
        assertTrue(isValidEmail("abc@yahoo.com"));
    }

    @Test
    public void testValidEmail3() {
        assertTrue(isValidEmail("tranb@fpt.edu.vn"));
    }

    @Test
    public void testValidEmail4() {
        assertTrue(isValidEmail("test123@domain.co.uk"));
    }

    @Test
    public void testValidEmailWithPlus() {
        assertTrue(isValidEmail("user+tag@example.com"));
    }

    @Test
    public void testValidEmailWithDot() {
        assertTrue(isValidEmail("user.name@example.com"));
    }

    @Test
    public void testInvalidEmailDoubleAt() {
        assertFalse(isValidEmail("abc@@gmail.com"));
    }

    @Test
    public void testInvalidEmailNoAtSign() {
        assertFalse(isValidEmail("testdomain"));
    }

    @Test
    public void testInvalidEmailNoDomain() {
        assertFalse(isValidEmail("test@domain"));
    }

    @Test
    public void testInvalidEmailEmpty() {
        assertFalse(isValidEmail(""));
    }

    @Test
    public void testInvalidEmailOnlySpaces() {
        assertFalse(isValidEmail("   "));
    }

    @Test
    public void testInvalidEmailLeadingSpace() {
        assertFalse(isValidEmail(" test@domain.com"));
    }

    @Test
    public void testInvalidEmailTrailingSpace() {
        assertFalse(isValidEmail("test@domain.com "));
    }

    @Test
    public void testInvalidEmailInternalSpace() {
        assertFalse(isValidEmail("test @domain.com"));
    }

    @Test
    public void testInvalidEmailNull() {
        assertFalse(isValidEmail(null));
    }

    @Test
    public void testInvalidEmailMissingTld() {
        assertFalse(isValidEmail("user@domain."));
    }

    @Test
    public void testInvalidEmailSpecialChars() {
        assertFalse(isValidEmail("user#@domain.com"));
    }

    @Test
    public void testEmailTokenizing() {
        String input = "abc@yahoo.com; test@domain.com; invalid@; @domain.com";
        String[] tokens = input.split(";", -1);

        assertEquals(4, tokens.length);
    }

    @Test
    public void testCountDelimiters() {
        String input = "email1@test.com;email2@test.com;;email3@test.com";
        int delimCount = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ';') delimCount++;
        }
        int total = delimCount + 1;

        assertEquals(3, delimCount);
        assertEquals(4, total);
    }

    @Test
    public void testEmptyString() {
        String input = "";
        assertTrue(input.trim().isEmpty());
    }
}

