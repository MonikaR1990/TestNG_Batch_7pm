package org.testngsection;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DependsOnTestEx 
{
	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test	//Test Case - 1
	public void openPage()
	{
		driver.get("https://the-internet.herokuapp.com/login");
		@Nullable
		String title = driver.getTitle();
		
		Assert.assertEquals(title, "The Internet");
	}
	
	//Test Case 2 = Login Test with URL check
	@Test(dependsOnMethods = "openPage")
	public void loginTest()
	{
		driver.findElement(By.id("username")).sendKeys("tomsmith");
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		
		driver.findElement(By.tagName("button")).click();
		
		@Nullable
		String currentUrl = driver.getCurrentUrl();
		
		Assert.assertTrue(currentUrl.contains("secure"));
	}
	
	//Test Case 3 = Secure Area Verify
	@Test(dependsOnMethods = "loginTest")
	public void secureAreaTest()
	{
		String secureText = driver.findElement(By.xpath("//h2[text()=' Secure Area']")).getText().trim();
	
		Assert.assertTrue(secureText.contains("Secure"));
	
	}
	
	//Test Case = Logout Test
	@Test(dependsOnMethods = "secureAreaTest")
	public void logoutTest()
	{
		driver.findElement(By.xpath("//a[@href='/logout']")).click();
		
		@Nullable
		String check = driver.findElement(By.cssSelector(".flash.success")).getAttribute("value");
	
		Assert.assertTrue(check.contains("success"));
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
}
