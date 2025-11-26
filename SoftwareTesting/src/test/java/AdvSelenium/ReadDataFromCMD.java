package AdvSelenium;

import org.testng.annotations.Test;

public class ReadDataFromCMD {
	@Test
	public void readDataFromCmd()
	{
	
		String Url = System.getProperty("url");
		String Browser = System.getProperty("browser");
		String Username = System.getProperty("username");
		String Password = System.getProperty("password");
		
		System.out.println("Environment data"+Url);
		System.out.println("Browser"+Browser);
		System.out.println("UserName"+Username);
		System.out.println("Password"+Password);
	}

}
