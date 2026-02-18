package page_Pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	@FindBy(id="email")
	WebElement fbEmailID;
	
	@FindBy(id="pass")
	WebElement fbPassword;
	
	@FindBy(name="login")
	WebElement fbLoginButton;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String email,String password) {
		fbEmailID.sendKeys(email);
		fbPassword.sendKeys(password);
	}
	
	public void login() {
		fbLoginButton.click();
	}
}
