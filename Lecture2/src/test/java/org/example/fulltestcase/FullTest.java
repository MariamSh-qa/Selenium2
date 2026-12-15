package org.example.fulltestcase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FullTest {
    WebDriver driver;

        @Test
            public void logInWithCorrectDataTest(){
            driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys(("secret_sauce"));
            driver.findElement(By.id("login-button")).click();

            //შემოწმება სწორად შესრულდა თუ არა.
            Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
            Assert.assertEquals(driver.findElement(By.className("title")).getText(), "Products", "არ დაემთხვა");
            driver.quit();
        }


        @Test
    public void  logInWithIncorrectDataTest(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name")).sendKeys("standard_user1");
            driver.findElement(By.id("password")).sendKeys(("secret_sauce"));
            driver.findElement(By.id("login-button")).click();

            Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(),"Epic sadface: Username and password do not match any user in this service");

            //იპოვა classname-ით. და შიგნით ნახა background-color
            Assert.assertEquals(driver.findElement(By.className("error-message-container")).getCssValue("background-color"),"rgba(226, 35, 26, 1)");

            driver.quit();
        }

}


