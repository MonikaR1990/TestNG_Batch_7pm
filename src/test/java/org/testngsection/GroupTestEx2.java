package org.testngsection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GroupTestEx2 
{
	WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com");
    }

    @Test(groups = "smoke")
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test(groups = "sanity")
    public void searchProductTest() {
        System.out.println("Search Product Test");
    }

    @Test(groups = "regression")
    public void addToCartTest() {
        System.out.println("Add To Cart Test");
    }

    @Test(groups = "regression")
    public void paymentTest() {
        System.out.println("Payment Test");
    }

    @Test(groups = {"smoke", "sanity"})
    public void logoutTest() {
        System.out.println("Logout Test");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
