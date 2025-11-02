package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class searchpage {
    public static void main(String[] args) throws InterruptedException {

        // Initialize the ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Open Rokomari
        driver.manage().window().maximize();
        driver.get("https://www.rokomari.com/");


        Thread.sleep(2000);


        WebElement searchBox = driver.findElement(By.id("js--search"));


        searchBox.sendKeys("Humayun Ahmed");


        WebElement searchButton = driver.findElement(By.cssSelector("button.search-btn"));
        searchButton.click();


        Thread.sleep(3000);


        System.out.println("Page Title: " + driver.getTitle());


        WebElement firstProduct = driver.findElement(By.cssSelector(".book-list-wrapper .book-title a"));
        System.out.println("First product: " + firstProduct.getText());


        driver.quit();
    }
}
