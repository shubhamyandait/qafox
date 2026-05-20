package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.QaFoxHomePage;
import pages.QaFoxLoginPage;
import pages.QaFoxMyAccountPage;

public class TC002_LoginTest extends BaseClass{

	@Test(groups= {"Master","Regression","Sanity"})
	public void verify_Login() {

		logger.info("**** start TC002_LoginTest ****");	
		try 
		{
			QaFoxHomePage home=new QaFoxHomePage(driver);
			QaFoxMyAccountPage myacc=new QaFoxMyAccountPage(driver);
			QaFoxLoginPage login=new QaFoxLoginPage(driver);
			
			home.clickQaFoxHomePageMyAccount();
			logger.info("**** click on MyAccount ****");
		
			home.clickQaFoxHomePageLogin();
			logger.info("**** click on Login ****");
			
			login.setQaFoxLoginPageEmail(getPropertyData("Email"));
			logger.info("**** enter email ****");
			
			login.setQaFocLoginPagePassword(getPropertyData("PWD"));
			logger.info("**** enter password ****");
			
			login.clickQaFoxLoginPageLoginBtn();
			logger.info("**** click login ****");
			
			boolean targetPage=myacc.isMyAccountPageExists();
			if(targetPage==true) {
				myacc.clickQaFoxMyAccountPageLogout();
				Assert.assertTrue(true);
			}else {
				Assert.assertTrue(false);
			}
	
		}catch(Exception e) {
		    logger.error("Test failed: " + e.getMessage());
			Assert.fail();
		}
		
		logger.info("**** end TC002_LoginTest  ****");
	}
	
}
