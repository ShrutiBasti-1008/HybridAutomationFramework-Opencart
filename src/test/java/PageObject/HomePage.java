package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	//constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}
	//locators	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMtAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath = "//a[normalize-space()='Login']")  //added login link step5
	WebElement LoginLink;
	
	//action methods
	public void clickMyAccount() {
		lnkMtAccount.click();
	}
	
	public void clickMyRegister() {
		lnkRegister.click();
	}
	
	public void clickLoginLink() {
		LoginLink.click();
	}
		
}
