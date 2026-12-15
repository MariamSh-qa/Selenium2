package org.example;

import org.testng.annotations.Test;

public class SmokeReg {

    @Test (testName = "testthird", groups = "Smoke")
    public void testA (){
        System.out.println("This is test A");
    }

    @Test (groups = "Smoke")
    public void testB (){
        System.out.println("This is test B");
    }

    @Test (groups = "Smoke")
    public void testC (){
        System.out.println("This is test C");
    }

    @Test
    public void testD (){
        System.out.println("This is test D");
    }
    @Test (groups = {"Regression", "Smoke"})
    public void testE() {
        System.out.println("This is test E");
    }
}
