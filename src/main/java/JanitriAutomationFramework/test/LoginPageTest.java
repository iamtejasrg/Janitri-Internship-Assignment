package JanitriAutomationFramework.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.JanitriAutomationFramework.base.BaseTest;
import JanitriAutomationFramework.page.LoginPage;

public class LoginPageTest extends BaseTest{

	@Test
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled when fields are empty");
    }
	
	@Test
    public void testPasswordMaskedbutton() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("randomPass");
        Assert.assertEquals(loginPage.getPasswordInputType(), "password", "Password should be masked by default");
        loginPage.togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "text", "Password should be visible after toggle");
    }
	
	@Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserId("wrongUser");
        loginPage.enterPassword("wrongPass");
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        System.out.println("Error Message: " + error);
        Assert.assertNotNull(error, "Error message should be displayed for invalid credentials");
    }
	
	@Test
    public void testPageElementsPresence() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isElementPresent(LoginPage.userIdInput), "User ID field should be present");
        Assert.assertTrue(loginPage.isElementPresent(LoginPage.passwordInput), "Password field should be present");
        Assert.assertTrue(loginPage.isElementPresent(LoginPage.passwordToggle), "Password visibility toggle should be present");
    }
}
