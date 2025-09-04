package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;
import PageObject.AccountRegistrationPage;
import PageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {


	@Test(groups = {"Regression","Master"})
	public void verify_account_registration() {
		
		logger.info("*****Stating TC001AccountRegistrationTest********");
		
		try {
		HomePage hp = new HomePage(driver);
		
		logger.info("Clicked on MyAccount");
		hp.clickMyAccount();
		logger.info("Clicked on Register");
		hp.clickMyRegister();
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		logger.info("providing customer details...");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+ "@gmail.com");  //randomly generated email
		regpage.settelephone(randomNumber());
		
		String password = randomAlpaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPwd(password);
		
		regpage.setAgree();
		regpage.setcontbtn();
		
		logger.info("Validation ...");
		String getconfirmMsg =  regpage.getConfirmationMsg();
		Assert.assertEquals(getconfirmMsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("Tets failed...");
			logger.debug("Debug failed...");
			Assert.fail();
		}
		
		logger.info("*****Finished TC001AccountRegistrationTest********");
		
	}
	
	
}
	