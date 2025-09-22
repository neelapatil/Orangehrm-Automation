package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddEmployee extends BasePage {

	public AddEmployee(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name ="firstName") WebElement txtFirstName;
	@FindBy(name="middleName") WebElement txtMiddleName;
	@FindBy(name="lastName") WebElement txtLastName;
	@FindBy(xpath="//button[@type='submit']") WebElement btSave;
	@FindBy(xpath="(//input[@class = 'oxd-input oxd-input--active'])[4]") WebElement txtLicenseNumber;
	
	
	public void setFirstname(String firstname) {
		txtFirstName.sendKeys(firstname);
	}
	
	public void setMiddlename(String middlename) {
		txtMiddleName.sendKeys(middlename);
	}
	
	public void setLastname(String lastname) {
		txtLastName.sendKeys("Sunny");
	}
	
	public void setSave() {
		btSave.click();
	}
	
	public void setLicenseNum(String Number) {
		txtLicenseNumber.sendKeys(Number);
	}

}
