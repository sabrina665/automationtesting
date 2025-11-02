package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
public class AppTest {
    public static  void main(String[]args){
         WebDriver browser = new ChromeDriver();
browser.get("https://www.rokomari.com/");
String actualtitle= browser.getTitle();
       System.out.println(actualtitle);






    }
}
