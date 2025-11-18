package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import page.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void testValidLogin()
	{
		
		LoginPage lp = new LoginPage(driver);
		lp.addEmailTextbox("admin@yourstore.com");
		lp.addPasscode("admin");
		lp.loginbtn();
		
		System.out.println("The titel is : " +driver.getTitle());
	//	Assert.assertEquals(driver.getTitle(), "Dashboard");
	}
	
}
