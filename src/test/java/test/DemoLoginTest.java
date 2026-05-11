package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest1;
import page.CartPage;
import page.DemoLoginPage;
import page.ProductPage;

public class DemoLoginTest extends BaseTest1 {
		@Test
		public void verifyValidLogin() {
			
				DemoLoginPage login = new DemoLoginPage(driver);
				login.login("standard_user", "secret_sauce");
				
				logger.info("Susscessfully logged");
				
		       ProductPage page = new ProductPage(driver);
		       page.items();
		       page.goToCart();
		       
		       CartPage Page= new CartPage(driver);
		       Page.clickCheckout();
		       Page.enterDetails("Tester", "A", "560073");
		       Page.finish();
		       
		       String actualMsg = Page.getSuccessMessage();
		       Assert.assertEquals(actualMsg, "Thank you for your order!");
		       
		}
		
				

}
