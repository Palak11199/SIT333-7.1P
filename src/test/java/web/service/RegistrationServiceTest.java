package web.service;

import org.junit.Assert;
import org.junit.Test;

public class RegistrationServiceTest {

    @Test
    public void testValidRegistration() {
        Assert.assertTrue(
            RegistrationService.register("Palak", "Sharma", "palak@gmail.com", "1990-01-01")
        );
    }

    @Test
    public void testEmptyFields() {
        Assert.assertFalse(
            RegistrationService.register("", "", "", "")
        );
    }

    @Test
    public void testInvalidEmail() {
        Assert.assertFalse(
            RegistrationService.register("Palak", "Sharma", "palakgmail.com", "1990-01-01")
        );
    }

    @Test
    public void testInvalidDOB() {
        Assert.assertFalse(
            RegistrationService.register("Palak", "Sharma", "palak@gmail.com", "01-01-1990")
        );
    }

    @Test
    public void testShortName() {
        Assert.assertFalse(
            RegistrationService.register("P", "S", "palak@gmail.com", "1990-01-01")
        );
    }
}