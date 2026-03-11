package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductTest extends BaseTest {
@Test
public void verifyProductPageTest() {

	LoginPage loginPage = new LoginPage(driver);
	ProductsPage productsPage = new ProductsPage(driver);
	
	//Login to application
	loginPage.login("standard_user","secret_sauce");
	
	//Verify product title
    Assert.assertTrue(productsPage.productTitleName(),"Product title is not displayed");
    
	//Verify SwagLabs title
    Assert.assertTrue(productsPage.SwagLabsTitleName(),"Swag Labs title is not displayed");
    
    //Verify burgerMenu tab
    Assert.assertTrue(productsPage.isBurgerMenuTabVisible(),"Burger menu tab is not visible");
	
    //Verify burgerMenu tab clickable
    Assert.assertTrue(productsPage.isBurgerMenuClickable(),"Burger menu tab is not visible");
    
    //click burger menu
    productsPage.clickBurgerMenu();
    
    //Verify cart icon
    Assert.assertTrue(productsPage.isCartIconVisible(),"Cart icon is not displayed");
    
    //Verify cart icon clickable
    Assert.assertTrue(productsPage.isCartIconClickable(),"Cart icon is not clickable");
     
    //Verify sort icon
    Assert.assertTrue(productsPage.isSortIconVisible(),"Sort icon is not visible");
    
    //Verify sort icon is clickable
    Assert.assertTrue(productsPage.isSortIconClickable(),"Sort icon is not clickable");
    
    //Verify all products are displayed
    Assert.assertTrue(productsPage.areAllProductsDisplayed(),"All products are not displayed");
    
    
}
	

}
