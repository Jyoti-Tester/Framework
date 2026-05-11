package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	WebDriver driver;

	By item_1 = By.id("add-to-cart-sauce-labs-backpack");
	By item_2 = By.id("add-to-cart-sauce-labs-bike-light");
	By cartIcon = By.id("shopping_cart_container");

	public ProductPage(WebDriver driver) {
		this.driver = driver;
	}

	public void items() {
		driver.findElement(item_1).click();
		driver.findElement(item_2).click();
	}
	
	public void goToCart() {
		driver.findElement(cartIcon).click();
	}

	
		
	
}

