package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage  extends BasePage{

	//constructor
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txtTelephone;
	
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtConfirmpassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chckPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btnContinue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	
	//action methods
	public void setFirstName(String firstname) {
		txtFirstName.sendKeys(firstname);
	}
	
	public void setLastName(String LastName) {
		txtLastName.sendKeys(LastName);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void settelephone(String tele) {
		txtTelephone.sendKeys(tele);
	}
	
	
	public void setPassword(String password) {
		txtpassword.sendKeys(password);
	}
	
	
	public void setConfirmPwd(String confirmpwd) {
		txtConfirmpassword.sendKeys(confirmpwd);
	}
	
	

	public void setAgree() {
		chckPolicy.click();
	}
	

	public void setcontbtn() {
		btnContinue.click();
	}
	
	
	public String getConfirmationMsg() {
		try {
		 return (msgConfirmation.getText());
		 
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	
	
}
