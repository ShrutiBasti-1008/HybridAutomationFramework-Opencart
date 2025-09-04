package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.LoginPageRegistration;
import PageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

	
	@Test(dataProvider ="LoginData",dataProviderClass = DataProviders.class,groups="DataDriven")  // we need to mention another parameter if the data provider class is present in different package
	public void verify_loginDDT(String email, String pwd,String exp) {
		
		logger.info("-------Starting TC003Login_DDT ------- ");   
		
	try {
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLoginLink();
		
	LoginPageRegistration lp = new LoginPageRegistration(driver);
	lp.setLoginpageEmail(email);
	lp.setLoginpagepwd(pwd);
	lp.setLoginbtn();
	
	MyAccountPage ap = new MyAccountPage(driver);
	boolean targetpage = ap.isMyAccountPageExist();
	
	/* Data is valid - login success --> test pass--> click logout
	 * 					login failed--> test fail
	 * 
	 * Data is invalid-- login success--> test fails--> click logout
	 * 						login fail--> test pass
	 *  
	 *  */
	
	if(exp.equalsIgnoreCase("Valid")) {
		
		if(targetpage== true) {
			
			ap.clicklogout();
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
		
	}
	
	if(exp.equalsIgnoreCase("Invalid")) {
		if(targetpage== true) {
			
			ap.clicklogout();
			Assert.assertTrue(false);
		}
			
		else {
			Assert.assertTrue(true);
			
		}

	}
	
	} //end try block
	
	catch(Exception e) {
		
		Assert.fail();
	}
	
	logger.info("-------TC003Login_DDT Ended------- ");   
	
	}



}



