package org.testngsection;

import org.testng.annotations.DataProvider;

public class LoginData 
{
	@DataProvider(name = "logindata")
	public Object[][] getData()
	{
		return new Object[][]
				{
					{"Bala","Bala@123"},
					{"Meena", "Meena@123"},
					{"tomsmith", "SuperSecretPassword!"},
					{"Raghu", "Raghu@123"},
					{"Jegathessh", "Jega@13"}
				};
		
	}
}
