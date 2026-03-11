package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void validLoginTest() {
	
	LoginPage loginpage = new LoginPage(driver);
	loginpage.login("standard_user", "secret_sauce");
	
	//Get current URL
	
	 String currentUrl = driver.getCurrentUrl();
     Assert.assertTrue(currentUrl.contains("inventory"), "User is not navigated to Products page after valid login");
    
	
	}
	 @Test
	 public void invalidLoginPage() {
		 LoginPage loginpage = new LoginPage(driver);
		 loginpage.login("error_user", "error_pass");
		 String actualError = loginpage.getErrorMessage();
		 String expectedError = "Epic sadface: Username and password do not match any user in this service";
		 Assert.assertEquals(actualError, expectedError,"Error message is not matching for invalid login");
	 }

}
