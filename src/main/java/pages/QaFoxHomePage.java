package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class QaFoxHomePage extends BasePage {

	public QaFoxHomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	private WebElement lnkMyaccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	private WebElement lnkRegister;
	
	@FindBy(xpath="(//a[normalize-space()='Login'])[1]")
	private WebElement lnkLogin;
	
	public void clickQaFoxHomePageMyAccount() {
		lnkMyaccount.click();
	}
	
	public void clickQaFoxHomePageRegister() {
		lnkRegister.click();
	}
	
	public void clickQaFoxHomePageLogin()
	{
		lnkLogin.click();
	}
	
}
