package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.homePage;
import pageObjects.registrationPage;
import testBase.baseClass;

public class TC001_AccountRegistrationTest extends baseClass {
	
	@Test(groups={"Regression","Master"})
	public void verifyAccountRegistration() {
		logger.info("*************Starting TC001_AccountRegistrationTest*******************");
		
		try {
		
		homePage hp= new homePage(driver);
		
		hp.clickMyAccount();
		logger.info("Clicked on My Account");
		hp.clickRegister();
		logger.info("Clicked on Register Link");
		
		registrationPage rp= new registrationPage(driver);
		logger.info("Providing Customer Details");
		rp.setFirstName(GenerateRandomString().toUpperCase());
		rp.setLastName(GenerateRandomString().toUpperCase());
		rp.setEmail(GenerateRandomString()+"@gmail.com");
		rp.setTelephone(GenerateRandomNumber());
		String password=GenerateRandomPassword();
		rp.setPassword(password);
		rp.setPasswordConfirm(password);
		rp.clickAgree();
		rp.clickContinue();
		logger.info("Clicked on continue Button");
		logger.info("Validated expected Message");
		if(rp.confirmMsg().equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test is failed");
			logger.debug("Debug Logs");
			Assert.assertTrue(false);
			
		}
		}
		catch(Exception e) {
			
			Assert.fail();
		}
		logger.info("*************Completed TC001_AccountRegistrationTest*******************");
		
		
	}
	
 
}
