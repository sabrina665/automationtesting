package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class deletefromcart {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.rokomari.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // 🔍 Step 1: Search product (press Enter instead of clicking button)
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("js--search")));
            searchBox.sendKeys("Humayun Ahmed");
            searchBox.sendKeys(Keys.ENTER); // ✅ Use Enter key instead of button click

            // 🕐 Wait for results
            WebElement firstBook = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".book-title a")));
            firstBook.click();

            // 🧾 Close popup if appears
            try {
                WebElement popupClose = driver.findElement(By.cssSelector(".popup-close"));
                popupClose.click();
            } catch (Exception e) {
                System.out.println("No popup to close.");
            }

            // 🛒 Step 2: Add to cart
            WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("js--add-to-cart")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCart);
            addToCart.click();

            // 🛍️ Step 3: Go to cart
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".cart-icon")));
            cartIcon.click();

            // ❌ Step 4: Delete product
            WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".cart-item-remove")));
            deleteButton.click();

            // ✅ Step 5: Verify cart empty
            Thread.sleep(2000);
            String source = driver.getPageSource();
            if (source.contains("Your cart is empty") || source.contains("Cart is empty"))
                System.out.println("✅ Product deleted successfully!");
            else
                System.out.println("⚠️ Cart may not be empty yet.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
