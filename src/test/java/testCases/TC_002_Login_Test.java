package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.homePage;
import testBase.baseClass;



public class TC_002_Login_Test extends baseClass{
	
	
	@Test(groups={"Sanity","Master"})
	public void verifyLogin() throws Exception {
		logger.info("**************Starting TC_002_LoginTest******************");
		
		homePage hp= new homePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp= new LoginPage(driver);
		Thread.sleep(2000);
		logger.info("INPUT EMAIL");
	    lp.setEmail(prop.getProperty("userName"));

	    logger.info("INPUT PASSWORD");
	    lp.setPassword(prop.getProperty("password"));
		
		logger.info("CLICKING ON LOGIN!!!");
		lp.clickLogin();
		
		MyAccountPage mcp= new MyAccountPage(driver);
		boolean target= mcp.isMyAccountExists();
		Assert.assertEquals(target, true);
		
		logger.info("**************Ending TC_002_LoginTest******************");
	}
}
