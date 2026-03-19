package org.testngsection;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest 
{
	
	
	@Test(dataProvider = "logindata", dataProviderClass=LoginData.class)
	public void loginTest(String username, String password) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(2000);
		
		@Nullable
		String currentUrl = driver.getCurrentUrl();
		
		Assert.assertTrue(currentUrl.contains("secure"));
		
		System.out.println(username + " | " + password);
		
		driver.quit();
		
	}
}

