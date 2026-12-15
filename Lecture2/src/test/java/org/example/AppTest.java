package org.example;
import org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AppTest {


        @Test (priority = 3, testName = "testthird")
        public void testA (){
            System.out.println("This is test A");
        }

        @Test (priority = 2, groups = "Smoke")
        public void testB (){
            System.out.println("This is test B");
        }

        @Test (priority = 1)
        public void testC (){
            System.out.println("This is test C");
        }
}


