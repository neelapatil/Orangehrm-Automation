package pageObjects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy (xpath = "//input[@name = 'username']")
	WebElement txtUsername;
	
	@FindBy (xpath = "//input[@name = 'password']")
	WebElement txtPassword;
	
	@FindBy (xpath = "//*[@type = 'submit']")
	WebElement btLogin;
	
	
	public void setUsername(String username) {
		txtUsername.sendKeys(username);
	}
	
	public void setPassword(String password) {
		txtPassword.sendKeys(password);
	}
	
	public void setLogin() {
		btLogin.click();
	}
		


}
