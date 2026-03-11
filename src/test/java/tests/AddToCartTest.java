package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;
import pages.LoginPage;

public class AddToCartTest extends BaseTest {
	@Test
	public void verifyAddToCartTest() {
		
		LoginPage  loginpage = new LoginPage(driver);
		AddToCartPage addToCartPage = new AddToCartPage(driver);
		//Login to application
		loginpage.login("standard_user","secret_sauce");
		
	//Verifying product name
		Assert.assertEquals(addToCartPage.productName(), "Sauce Labs Backpack", "Product name is mismatched");
	//Verify Product description
		Assert.assertEquals(addToCartPage.productDesc(),"carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.","Product description is not displayed");
	//Verify Product price
		Assert.assertEquals(addToCartPage.productPrice(),"$29.99","Product price is not displayed");
	//Click add to cart button
		addToCartPage.clickAddToCartButton();
	//Verify button change to remove
		Assert.assertTrue(addToCartPage.removeBtnVisible(),"remove button is not displayed");
	}
}