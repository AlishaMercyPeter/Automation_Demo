package test_Pkg;

import org.testng.annotations.Test;

import basic_Pkg.BaseClass;
import page_Pkg.LoginPage;

public class LoginTest extends BaseClass{

	@Test
	public void login() {
		LoginPage ob = new LoginPage(driver);
		ob.setValues("abc.def@gmail.com","abcdefPassword");
		ob.login();
	}
}
