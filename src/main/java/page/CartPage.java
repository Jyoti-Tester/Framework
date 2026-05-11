package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;

    By checkout = By.id("checkout");
    By f_name = By.id("first-name");
    By l_name = By.id("last-name");
    By z_code = By.id("postal-code");
    By Ctn_btn = By.id("continue");
    By finishbtn = By.id("finish");
    By successMsg = By.xpath("//h2[text()='Thank you for your order!']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Step 1: Click Checkout
    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(checkout));
        checkoutBtn.click();
    }

    // Step 2: Enter user details
    public void enterDetails(String fName, String lName, String Code) {
        driver.findElement(f_name).sendKeys(fName);
        driver.findElement(l_name).sendKeys(lName);
        driver.findElement(z_code).sendKeys(Code);
        driver.findElement(Ctn_btn).click();
    }

    // Step 3: Finish checkout
    public void finish() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement finish = wait.until(
                ExpectedConditions.elementToBeClickable(finishbtn));
        finish.click();
    }

    // Step 4: Validate success message
    public String getSuccessMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement msg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMsg));

        return msg.getText();
    }
}
