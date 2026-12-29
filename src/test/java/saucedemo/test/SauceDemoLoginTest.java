package saucedemo.test;

import org.testng.annotations.Test;

import saucedemo.base.SauceDemoBaseClass;
import utility.ConfigReader;

public class SauceDemoLoginTest extends SauceDemoBaseClass {
	
	@Test
	public void loginMethod()
	{
		String username=ConfigReader.getProperty("username");
		String password=ConfigReader.getProperty("password");
		login.setValues(username,password);
		login.loginClick();
	}

}
