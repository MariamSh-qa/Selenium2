package org.example.beforeafter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class BeforeMethod {
    WebDriver driver;

    //beforemethod რაც საერთო არის შემიძლია გავიტანო, ყოველი ტესტის გაშვების შემდეგ სრულდება.
    @org.testng.annotations.BeforeMethod
    public void beforeMethod(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void openYoutube(){
        driver.get("https://www.youtube.com/");
    }

    @Test
    public void openGoogle(){
        driver.get("https://www.google.com/");
    }


    @AfterMethod //ყოველი ტესტის გაშვების შემდეგ სრულდება.
    public void afterMethod(){
        driver.close();
    }




}
