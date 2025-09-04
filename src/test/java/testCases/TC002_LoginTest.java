package testCases;

import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.LoginPageRegistration;
import PageObject.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest  extends BaseClass{

	
	@Test(groups = {"Sanity","Master"})
	public void verify_login() {
			
		try {
		logger.info("----Starting Login Test------------");
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLoginLink();
			
	LoginPageRegistration lp = new LoginPageRegistration(driver);
	lp.setLoginpageEmail(p.getProperty("email"));
	lp.setLoginpagepwd(p.getProperty("password"));
	lp.setLoginbtn();
	
	MyAccountPage ap = new MyAccountPage(driver);
	boolean targetpage = ap.isMyAccountPageExist();
	//Assert.assertEquals(targetpage, true,"Login Failed");
	Assert.assertTrue(targetpage);
	}	
	
	catch(Exception e) {
		Assert.fail();
	}
	logger.info("-------Finished Login test------");
	
	}
	
}
