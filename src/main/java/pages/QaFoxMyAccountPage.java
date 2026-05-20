package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class QaFoxMyAccountPage extends BasePage{

	public QaFoxMyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	private WebElement msgHeader;
	
	@FindBy(xpath="(//a[text()='Logout'])[2]")
	private WebElement lnkLogout;
	
	public boolean isMyAccountPageExists() {
		try {
			return msgHeader.isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
	
	public void clickQaFoxMyAccountPageLogout() {
		lnkLogout.click();
	}
	
	
}
