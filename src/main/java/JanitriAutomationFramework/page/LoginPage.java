package JanitriAutomationFramework.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// Locators
	
	public static By userIdInput = By.id("userId");
	public static By passwordInput = By.id("password");
	public static By loginButton = By.xpath("//button[contains(text(),'Login')]");
	public static By passwordToggle = By.cssSelector("button[aria-label='toggle password visibility']");
	private By errorMessage = By.cssSelector(".MuiAlert-message"); 
	
    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public void enterUserId(String userId) {
        driver.findElement(userIdInput).clear();
        driver.findElement(userIdInput).sendKeys(userId);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getPasswordInputType() {
        return driver.findElement(passwordInput).getAttribute("type");
    }

    public void togglePasswordVisibility() {
        driver.findElement(passwordToggle).click();
    }

    public String getErrorMessage() {
        try {
            WebElement error = driver.findElement(errorMessage);
            return error.getText();
        } catch (Exception e) {
            return null;
        }
    }    
   
    public boolean isElementPresent(By locator) {
        return driver.findElements(locator).size() > 0;
    }	
}
