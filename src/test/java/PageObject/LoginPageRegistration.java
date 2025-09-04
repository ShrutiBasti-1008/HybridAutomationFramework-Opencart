package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageRegistration extends BasePage {

	public LoginPageRegistration(WebDriver driver) {
		
		super(driver);
	}
	
	//locators
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement loginPageEmail;
	
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement loginPagePassword;
	
	@FindBy(xpath = "//input[@value='Login']")
	WebElement loginbtn;
	
	
	//action methods
	public void setLoginpageEmail(String email) {
		loginPageEmail.sendKeys(email);
	}
	
	public void setLoginpagepwd(String pwd) {
		loginPagePassword.sendKeys(pwd);
	}
	
	public void setLoginbtn() {
		loginbtn.click();
	}
	
}
