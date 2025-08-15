package TestNG;

import org.testng.annotations.Test;

public class DependOnMethoExample {

    @Test
    public void verifyLogin(){
        System.out.println("verifyLogin");
    }

    @Test
    public void verifyHomePage(){
        System.out.println("verifyHomePage");
    }

    @Test
    public void AccountCreation(){
        System.out.println("AccountCreation");
    }
}
