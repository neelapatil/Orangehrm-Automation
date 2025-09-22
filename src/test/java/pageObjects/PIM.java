package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PIM extends BasePage{

	public PIM(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (linkText = "Add Employee")
	WebElement addEmployee;
	
	public void setEmployee() {
		addEmployee.click();
	}

}
