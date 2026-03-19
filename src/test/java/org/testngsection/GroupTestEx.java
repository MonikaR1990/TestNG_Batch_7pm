package org.testngsection;

import org.testng.annotations.Test;

public class GroupTestEx 
{
	@Test(groups = {"apple"})
	public void testApple()
	{
		System.out.println("Tested Apple Phone Features");
	}
	
	@Test(groups = {"samsung"})
	public void testSamsung()
	{
		System.out.println("Tested Sammsung Phone Features");
	}
	
	@Test(groups = {"realMe"})
	public void testRealme()
	{
		System.out.println("Tested Samsung Phone Features");
	}
	@Test(groups = {"vivo"})
	public void testVivo()
	{
		System.out.println("Tested Vivo Phone Features");
	}
	@Test(groups = {"apple", "vivo"})
	public void testAppleVivo()
	{
		System.out.println("Tested Apple and Vivo Phone Features");
	}
}
