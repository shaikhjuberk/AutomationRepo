package TestNG;

import org.testng.annotations.Test;

public class InvocationCountParameter {

    // Repeated method Execution Count
    @Test(invocationCount = 100, invocationTimeOut = 10)
    public void testCheck(){
        System.out.println("check");

    }
}
