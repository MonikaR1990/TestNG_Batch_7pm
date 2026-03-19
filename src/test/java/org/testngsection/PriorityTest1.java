package org.testngsection;

import org.testng.annotations.Test;

public class PriorityTest1
{
	@Test(priority = 1)
	public void openBrowser()
	{
		System.out.println("1. Browser OPened");
	}
	
	@Test(priority = 2)
	public void login()
	{
		System.out.println("2. User Logged In");
	}
	
	@Test(priority = 3)
	public void searchProduct()
	{
		System.out.println("3. Search Product");
	}
	
	@Test(priority = 4)
	public void payment()
	{
		System.out.println("4. Payment Sucessful");
	}
	
	@Test(priority = 1)
	public void logout()
	{
		System.out.println("5. Logout Successfully");
	}

}
