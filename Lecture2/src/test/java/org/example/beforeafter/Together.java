package org.example.beforeafter;

import org.testng.annotations.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Together {

    @BeforeClass
    public void beforeClass(){
        System.out.println("This is test BeforeClass");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("This is test BeforeMethod");
    }

    @Test
    public void testA () {
        System.out.println("This is test test A");
    }

    @Test
    public void testB () {
        System.out.println("This is test test B");
    }


    @AfterMethod
    public void afterMethod(){
        System.out.println("This is test AfterMethod");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("This is test AfterClass");
    }

}
