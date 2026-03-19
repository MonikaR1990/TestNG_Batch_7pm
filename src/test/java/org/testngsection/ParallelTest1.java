package org.testngsection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTest1 
{
	
	@Test
	public void openGoogle() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.quit();
	}
	
	@Test
	public void openBing() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.bing.com");
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	@Test
	public void openYahoo() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://in.search.yahoo.com/");
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.quit();
		
	}
}
