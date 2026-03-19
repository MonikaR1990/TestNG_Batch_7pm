package org.testngsection;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert1 
{
	@Test
	public void test()
	{
		SoftAssert sa = new SoftAssert();
		
		System.out.println("Hello Assert");
		
		sa.assertEquals("admin", "admin123"); //failure
		
		System.out.println("How Are You?");
		
		sa.assertAll();
	
	}
}
