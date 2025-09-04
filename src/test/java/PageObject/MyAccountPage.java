package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
	//constructor
	public  MyAccountPage(WebDriver driver) {
	 
	 super(driver);
 }
	
	
	//locator
	@FindBy(xpath = "//h2[normalize-space()='My Account']")
	WebElement msgHeading;
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutlink;
	
	//action method
	public boolean isMyAccountPageExist() {
		
		try {
				return msgHeading.isDisplayed();
		}
		catch(Exception e) {
			
			return false;
		}
		
	}
	
	public void clicklogout() {
		logoutlink.click();
	}
}
