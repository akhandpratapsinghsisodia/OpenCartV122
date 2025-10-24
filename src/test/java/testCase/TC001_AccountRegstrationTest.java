package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;



import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegstrationTest extends BaseClass{
	
	@Test
	public void verify_account_registration()
	{
		logger.info("*****Starting TC001_AccountRegistrationPage*****");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("clicked my account link");
		hp.clickRegister();
		logger.info("Clicking on Registration link");
AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		logger.info("providing customewr details");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
		regpage.setTelephone(randomeNumber());
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.clickAgree();;
		regpage.submtbutton();
		logger.info("Validating expected msg");
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}catch(Exception e) {
		logger.error("Test failed....");
		logger.debug("debug logs....");
		Assert.fail();
	}
		logger.info("*******Finished TC001******");
	}
}
