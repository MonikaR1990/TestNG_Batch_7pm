package org.testngsection;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert1 
{
	@Test
	public void loginTest()
	{
		System.out.println("Before Assertion");
		
		Assert.assertEquals("Admin", "Admin"); //pass 
		
		System.out.println("After Assertion");
		
		Assert.assertTrue(5==4);
		
		System.out.println("Check Complete");
		
		
		
	}
}
	