package TestNG;

import org.testng.annotations.Test;

public class PriorityExample {

    @Test (priority = 1)
    public void testZ(){
        System.out.println("TEST Z");
    }

    @Test (priority = 1)
    public void testB(){
        System.out.println("TEST B");
    }

    @Test
    public void test(){
        System.out.println("TEST");
    }

    @Test (priority = 2)
    public void testM(){
        System.out.println("TEST M");
    }

    @Test (priority = 3)
    public void testY(){
        System.out.println("Y");
    }

    @Test (priority = -2)
    public void testM2(){
        System.out.println("TEST -2");
    }

    @Test (priority = -3)
    public void testM3(){
        System.out.println("-3");
    }

    @Test (priority = 4)
    public void testP(){
        System.out.println("P");
    }

    @Test(priority = 5)
    public void testA(){
        System.out.println("A");
    }

    @Test(priority = 'C')
    public void testPriorityC(){
        System.out.println("testPriorityC");
    }



}
