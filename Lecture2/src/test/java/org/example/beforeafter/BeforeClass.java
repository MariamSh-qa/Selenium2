package org.example.beforeafter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class BeforeClass {
    WebDriver driver;

    //ერთხელ ტესტის დასაწყისში.
    @org.testng.annotations.BeforeClass
    public void beforeClass(){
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


    @AfterClass //ერთხელ საბოლოო ტესტის დასრულების შემდეგ
    public void afterClass(){
        driver.close();
    }

}

