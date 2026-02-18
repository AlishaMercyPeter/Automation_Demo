package page_Pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatePage {

	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"reg_pages_msg\"]/a")
	WebElement createPgLink;
	
	@FindBy(xpath = "//*[@id=\"facebook\"]/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div[1]/div[2]/div/div[1]/div/span/span")
	WebElement declineCookie;
	
	@FindBy(xpath = "//*[@id=\"u_0_0_CY\"]/span")
	WebElement loginButton;
	
	public CreatePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void createPg() {
		createPgLink.click();
	}
	
	public void declineCookie() {
		declineCookie.click();
	}
	public void joinLogin() {
		loginButton.click();
	}
}
