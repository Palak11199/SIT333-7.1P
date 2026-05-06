package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginServiceUnitTest {

    // ================================
    // ✅ SUCCESS TEST
    // ================================
    @Test
    public void testLoginSuccess() {
        boolean result = LoginService.login("palak", "palak_pass", "1990-01-01");
        Assert.assertTrue(result);
    }

    // ================================
    // ❌ WRONG PASSWORD
    // ================================
    @Test
    public void testLoginFail_WrongPassword() {
        boolean result = LoginService.login("palak", "wrong", "1990-01-01");
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ WRONG USERNAME
    // ================================
    @Test
    public void testLoginFail_WrongUsername() {
        boolean result = LoginService.login("wrong", "palak_pass", "1990-01-01");
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ WRONG DOB
    // ================================
    @Test
    public void testLoginFail_WrongDOB() {
        boolean result = LoginService.login("palak", "palak_pass", "2000-01-01");
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ EMPTY FIELDS
    // ================================
    @Test
    public void testLoginFail_EmptyFields() {
        boolean result = LoginService.login("", "", "");
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ NULL INPUT
    // ================================
    @Test
    public void testLoginFail_NullValues() {
        boolean result = LoginService.login(null, null, null);
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ INVALID DOB FORMAT
    // ================================
    @Test
    public void testLoginFail_InvalidDOBFormat() {
        boolean result = LoginService.login("palak", "palak_pass", "01-01-1990");
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ SHORT USERNAME
    // ================================
    @Test
    public void testLoginFail_ShortUsername() {
        boolean result = LoginService.login("pa", "palak_pass", "1990-01-01");
        Assert.assertFalse(result);
    }

    // ================================
    // ❌ SHORT PASSWORD
    // ================================
    @Test
    public void testLoginFail_ShortPassword() {
        boolean result = LoginService.login("palak", "123", "1990-01-01");
        Assert.assertFalse(result);
    }
}