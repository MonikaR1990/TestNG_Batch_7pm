package org.testngsection;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login_Test_All_Annotation 
{
	
	WebDriver driver; //Instance Variable
	
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("Before Suite - Suite Setup Started");
	}
	
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("Before Test - Test Level Setup");
	}
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Before Class - Launch Browser");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		

	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before Method - Open Login Page");
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	
	@Test
	public void validLoginTest() throws InterruptedException
	{
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		
		driver.findElement(By.id("submit")).click();
		
		Thread.sleep(2000);
		
		@Nullable
		String currentUrl = driver.getCurrentUrl(); //https://practicetestautomation.com/logged-in-successfully/
		
		Assert.assertTrue(currentUrl.contains("logged-in-successfully"));
	}
	
	@Test
	public void inValidLoginTest() throws InterruptedException
	{
		driver.findElement(By.id("username")).sendKeys("aduyu3");
		driver.findElement(By.id("password")).sendKeys("7347364");
		
		driver.findElement(By.id("submit")).click();
		
		Thread.sleep(2000);
		
		@Nullable
		String currentUrl = driver.getCurrentUrl(); //https://practicetestautomation.com/practice-test-login/
		
		Assert.assertFalse(currentUrl.contains("logged-in-successfully"));
		
		
		
	}
	
	@AfterMethod
	public void afterMethod()
	{
		driver.manage().deleteAllCookies();
	}
	
	@AfterClass
	public void afterClass()
	{
		driver.quit();
	}
	@AfterTest
	public void afterTest()
	{
		  System.out.println("AfterTest - Test Level Completed");
	}
	
	@AfterSuite
	public void afterSuite() 
	{
        System.out.println("AfterSuite - Suite Execution Finished");
    }
	
}
