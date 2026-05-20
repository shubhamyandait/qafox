package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import utils.DataProviders;
import pages.QaFoxHomePage;
import pages.QaFoxLoginPage;
import pages.QaFoxMyAccountPage;

public class TC003_LoginDDT extends BaseClass{

	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	public void verify_loginDDT(String email, String password, String exp) {
		
		logger.info("***** TC003_LoginDTT Starting ******");
		try {	
			QaFoxHomePage home=new QaFoxHomePage(driver);
			QaFoxLoginPage login=new QaFoxLoginPage(driver);
			QaFoxMyAccountPage myacc=new QaFoxMyAccountPage(driver);
			
			home.clickQaFoxHomePageMyAccount();
			logger.info("**** click My Account *****");
			
			home.clickQaFoxHomePageLogin();
			logger.info("**** click Login *****");
			
			login.setQaFoxLoginPageEmail(email);
			logger.info("**** enter email ****");
			
			login.setQaFocLoginPagePassword(password);
			logger.info("**** enter password ****");
			
			login.clickQaFoxLoginPageLoginBtn();
			logger.info("**** click login button ****");
		
			boolean targetPage =myacc.isMyAccountPageExists();		
			 
			if(exp.equalsIgnoreCase("valid")) {
				if(targetPage == true) {
					myacc.clickQaFoxMyAccountPageLogout();
					Assert.assertTrue(true);
				}
				else {
					Assert.assertTrue(false);
				}
			}
			if(exp.equalsIgnoreCase("invalid")) {
				if(targetPage==true) {
					myacc.clickQaFoxMyAccountPageLogout();
					Assert.assertTrue(false);
				}
				else {
					Assert.assertTrue(true);
				}
			}
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("**** end TC003_LoginDDT ****");
	}
}
