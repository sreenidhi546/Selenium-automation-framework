package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//input[@name='username']")
	private WebElement userNameTextBox;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement passwordTextBox;
	
	@FindBy(xpath = "//button[normalize-space()='Login']")
	private WebElement loginBtn;
	
	public void enterUserName(String userName) {
		userNameTextBox.clear();
		userNameTextBox.sendKeys(userName);
	}
	public void enterPassword(String password) {
		passwordTextBox.clear();
		passwordTextBox.sendKeys("password");
	}
	public void clickLogin() {
		loginBtn.click();
	}

}
