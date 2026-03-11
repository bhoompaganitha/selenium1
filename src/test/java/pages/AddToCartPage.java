package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddToCartPage {
	WebDriver driver;
	By addToCartProduct1 = By.id("add-to-cart-sauce-labs-backpack");
	By cartTitle = By.xpath("//span[text()='Your Cart']");
	By productName = By.xpath("//div[text()='Sauce Labs Backpack']");
	By productPrice1 = By.xpath("//div[@class='inventory_item_price']");
	By productDesc = By.xpath("//div[@class='inventory_item_desc']");
	By cartBadge = By.className("shopping_cart_badge");
	By removeBtn = By.id("remove-sauce-labs-backpack");
	By continueShoppingBtn = By.id("continue-shopping");
	By checkOutButton = By.id("checkout");
	//constructor
	  public AddToCartPage(WebDriver driver) {
	        this.driver = driver;
	    }
	public boolean isAddToCartVisible() {
    return driver.findElement(addToCartProduct1).isDisplayed();
	}   
    public boolean isAddToCartClickable() {
     return driver.findElement(addToCartProduct1).isEnabled();
    }  
    public void clickAddToCartButton() {
    	driver.findElement(addToCartProduct1).click(); 	
    }
    public boolean isCartPageDisplayed() {
     return driver.findElement(cartTitle).isDisplayed();
    }
    public String productName() {
    String actualName = driver.findElement(productName).getText();
    return actualName;   
    }

    public String productDesc() {
    String actualDesc = driver.findElement(productDesc).getText();
    return actualDesc;
    }
    public String productPrice() {
    String actualPrice =  driver.findElement(productPrice1).getText();
    return actualPrice;
    }
    public boolean removeBtnVisible() {
    	WebElement removeBtnElement = driver.findElement(removeBtn);
    	return removeBtnElement.isDisplayed();
    }
    public String getCartBadgeCount() {
    	return driver.findElement(cartBadge).getText();
    }

    public void clickContinueShoppingBtn() {
    	driver.findElement(continueShoppingBtn);
    }
    public void clickCheckOutBtn() {
    	driver.findElement(checkOutButton).click();
    	
    }
    
    
 }
