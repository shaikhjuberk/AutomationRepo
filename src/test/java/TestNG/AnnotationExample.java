package TestNG;

import org.testng.annotations.*;

public class AnnotationExample {

    @BeforeMethod
    public void setUp(){
        System.out.println("Before Method");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("Before Class");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("After Class");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("Before Test");
    }

    @AfterTest
    public void afterTest(){
        System.out.println("After Test");
    }

    @Test
    public void case1(){
        System.out.println("Case 1");
    }

    @Test
    public void case2(){
        System.out.println("Case 2");
    }

    @Test
    public void case3(){
        System.out.println("Case 3");
    }

    @Test
    public void case4(){
        System.out.println("Case 4");
    }

    @AfterMethod
    public void tearDown(){
        System.out.println("After Method");
    }
}
