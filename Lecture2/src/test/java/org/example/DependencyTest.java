package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest {
    
    

    @Test
    public void firstTest (){
        System.out.println("This is test A");
        Assert.assertEquals(10, 10);
    }

    //დაბეჭდავს თუ პირველი Success იქნება. თუ fail იქნება არ დაბეჭდავს მეორეს.
    @Test(dependsOnMethods = "firstTest")
    public void secondTest (){
        System.out.println("This is test B");
    }


}
