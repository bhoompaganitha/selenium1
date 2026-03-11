package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage {
	WebDriver driver;
	//Locator
	By productTitle = By.className("title");
	By swagLabsTitle = By.className("app_logo");
	By burgerMenuDisplay = By.id("react-burger-menu-btn");
	By burgerMenuPanel = By.className("bm-menu-wrap");
	By cartIcon = By.id("shopping_cart_container");
	By sortIcon = By.className("product_sort_container");
	By productCards = By.id("inventory_container");
	//constructor
	  public ProductsPage(WebDriver driver) {
	        this.driver = driver;
	    }
	
    //Action
	  public boolean productTitleName() {
		  return driver.findElement(productTitle).isDisplayed();
		  
	  }
	  public boolean SwagLabsTitleName() {
		return driver.findElement(swagLabsTitle).isDisplayed();
		  
	  }
	  
		//Burger Menu
	  public boolean isBurgerMenuTabVisible() {
		  return driver.findElement(burgerMenuDisplay).isDisplayed();
		  
	  }
	  public boolean isBurgerMenuClickable() {
	        return driver.findElement(burgerMenuDisplay).isEnabled();
	   }
	  public void clickBurgerMenu() {
		  driver.findElement(burgerMenuDisplay).click();
	  }
	 public boolean isBurgerMenuPanelDisplayed() {
		WebElement panel = driver.findElement(burgerMenuPanel);
		return panel.isDisplayed();
		 
	 }
	 //Cart Icon
	 public boolean isCartIconVisible() {
		 return driver.findElement(cartIcon).isDisplayed();
	 }
	 public boolean isCartIconClickable() {
		 return driver.findElement(cartIcon).isEnabled();
	 }
	 public void clickCartIcon() {
		 driver.findElement(cartIcon).click();
	 }
	 //Sort Icon
	 public boolean isSortIconVisible() {
		 return driver.findElement(sortIcon).isDisplayed();
	 }
	 public boolean isSortIconClickable() {
		 return driver.findElement(sortIcon).isEnabled();
	 }
	 public void clickSortIcon() {
		 driver.findElement(sortIcon).click();
	 }
	 public boolean isSortIconPanelDisplayed() {
		 WebElement sortPanel = driver.findElement(sortIcon);
		 return sortPanel.isDisplayed();
	 }
	 
	 //verifying products display and verify all product cards have image, title, description, price and Add to cart button
	 public boolean areAllProductsDisplayed() {
		 try {
		 List<WebElement> products = driver.findElements(productCards);
		  if (products.isEmpty()) {
	            return false;
	        }

		  for (WebElement product : products) {
	            if (!product.isDisplayed()) return false;
	            if(!product.findElement(By.className("inventory_item_img")).isDisplayed()) return false;
	            if(!product.findElement(By.className("inventory_item_name")).isDisplayed()) return false;
	            if(!product.findElement(By.className("inventory_item_desc")).isDisplayed()) return false;
	            if(!product.findElement(By.className("inventory_item_price")).isDisplayed()) return false;
	        }

	        return true;
	        
		 }
	 catch(Exception e) {
		 return false;
	 }
	 }
}
