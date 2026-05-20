package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.QaFoxAccountRegistrationPage;
import pages.QaFoxHomePage;

public class TC001_AccountRegistrationTest extends BaseClass {

	
	@Test(groups= {"Master","Regression","Sanity"})
	public void verify_account_registration() throws InterruptedException {
		
		try {
			logger.info("****start TC001_AccountRegistrationTest ****");
			
			QaFoxHomePage home=new QaFoxHomePage(driver);
			QaFoxAccountRegistrationPage acc=new QaFoxAccountRegistrationPage(driver);
			
			home.clickQaFoxHomePageMyAccount();
			logger.info("****click MyAccount ****");
			
			home.clickQaFoxHomePageRegister();
			logger.info("****click Register ****");
			
			acc.setQaFoxAccountRegistrationPageFirstName(randomString());
			acc.setQaFoxAccountRegistrationPageLastName(randomString());
			acc.setQaFoxAccountRegistrationPageEmail(randomString()+"@gmail.com");
			acc.setQaFoxAccountRegistrationPagePhone(randomNumeric());
			
			String pwd=randomAlphaNumeric();
			acc.setQaFoxAccountRegistrationPagePassword(pwd);
			acc.setQaFoxAccountRegistrationPageConfirmPassword(pwd);
			logger.info("**** enter user details ****");
			Thread.sleep(2000);
			acc.setQaFoxAccountRegistrationPagePrivacyPolicy();
			acc.clickQaFoxAccountRegistrationPageContinueBtn();
			logger.info("****click Continue button ****");
			
			logger.info("*** verify registration validation ****");
			String actualMsg=acc.getQaFoxAccountRegistrationPageConfirmationMsg();
			if(actualMsg.equals("Your Account Has Been Created!")) {
				Assert.assertTrue(true);
			}else {
				logger.error("test case failed");
				Assert.assertTrue(false);
			}
		
		}catch(Exception e) {
			logger.error("test case failed");
			Assert.fail();
		}
		logger.info("*** end execution ****");
		
	}
	

	
}
