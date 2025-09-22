package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashBoard extends BasePage{

		public DashBoard(WebDriver driver) {
			super(driver);
		}

		@FindBy (linkText ="PIM")
		WebElement link;
		
		public void setLink() {
			link.click();
		}

	}

