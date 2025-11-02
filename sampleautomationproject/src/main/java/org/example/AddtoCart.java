package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class AddToCartAutomation {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.rokomari.com/");
        Thread.sleep(2000);


        WebElement searchBox = driver.findElement(By.id("js--search"));
        searchBox.sendKeys("Humayun Ahmed");
        WebElement searchButton = driver.findElement(By.cssSelector("button.search-btn"));
        searchButton.click();
        Thread.sleep(3000);


        WebElement firstProduct = driver.findElement(By.cssSelector(".book-list-wrapper .book-title a"));
        firstProduct.click();
        Thread.sleep(3000);


        WebElement addToCartButton = driver.findElement(By.id("js--add-to-cart"));
        addToCartButton.click();
        Thread.sleep(3000);


        System.out.println("Title after adding to cart: " + driver.getTitle());


        WebElement cartIcon = driver.findElement(By.cssSelector(".cart-icon"));
        cartIcon.click();
        Thread.sleep(2000);

        System.out.println("Cart page title: " + driver.getTitle());


        driver.quit();
    }
}

