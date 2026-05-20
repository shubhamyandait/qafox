package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class QaFoxLoginPage extends BasePage {

	public QaFoxLoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement Email;
	
	@FindBy(xpath="//input[@id='input-password']")
	private WebElement PWD;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement btnLogin;
	
	public void setQaFoxLoginPageEmail(String email) {
		Email.sendKeys(email);
	}
	
	public void setQaFocLoginPagePassword(String pass) {
		PWD.sendKeys(pass);
	}
	
	public void clickQaFoxLoginPageLoginBtn() {
		btnLogin.click();
	}
	
}
