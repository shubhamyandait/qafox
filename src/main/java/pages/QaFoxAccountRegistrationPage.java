package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class QaFoxAccountRegistrationPage extends BasePage {

	public QaFoxAccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	private WebElement txtFirstname;

	@FindBy(xpath="//input[@id='input-lastname']")
	private WebElement txtLastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement txtEmail;

	@FindBy(xpath="//input[@id='input-telephone']")
	private WebElement txtPhone;

	@FindBy(xpath="//input[@id='input-password']")
	private WebElement txtPassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	private WebElement txtConfirmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	private WebElement chkPolicy;

	@FindBy(xpath="//input[@value='Continue']")
	private WebElement btnContinue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	private WebElement msgConfirmation;
	
	public void setQaFoxAccountRegistrationPageFirstName(String fname) {
		txtFirstname.sendKeys(fname);
	}
	
	public void setQaFoxAccountRegistrationPageLastName(String lname) {
		txtLastname.sendKeys(lname);
	}
	
	public void setQaFoxAccountRegistrationPageEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void setQaFoxAccountRegistrationPagePhone(String phone) {
		txtPhone.sendKeys(phone);
	}
	
	public void setQaFoxAccountRegistrationPagePassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void setQaFoxAccountRegistrationPageConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);
	}
	
	public void setQaFoxAccountRegistrationPagePrivacyPolicy() {
		chkPolicy.click();
	}
	
	public void clickQaFoxAccountRegistrationPageContinueBtn() {
		btnContinue.click();
	}
	
	public String getQaFoxAccountRegistrationPageConfirmationMsg() {
		try {
			return msgConfirmation.getText();
		}catch(Exception e) {
			return (e.getMessage());
		}
	}
	
}
