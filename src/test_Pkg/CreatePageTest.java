package test_Pkg;

import org.testng.annotations.Test;

import basic_Pkg.BaseClass;
import page_Pkg.CreatePage;

public class CreatePageTest extends BaseClass {
	
	@Test
	public void createPage() {
		CreatePage ob = new CreatePage(driver);
		ob.declineCookie();
		ob.createPg();
		ob.declineCookie();
		ob.joinLogin();
	}
}
