package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoLoginPage {
	
	WebDriver driver;
	
	By username = By.id("user-name");
	By Password = By.id("password");
	By Loginbtn = By.id("login-button");
	
	public DemoLoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void login(String user, String pass) 
	{
		// TODO Auto-generated method stub
		driver.findElement(username).sendKeys(user);
        driver.findElement(Password).sendKeys(pass);
        driver.findElement(Loginbtn).click();
		
	}
}
