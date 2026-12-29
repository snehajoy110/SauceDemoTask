package saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceDemoLoginPage {
	
	WebDriver driver;
	By loginUserName=By.id("user-name");
	By loginPassword=By.id("password");
	By loginButton=By.id("login-button");
	
	public SauceDemoLoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void setValues(String username,String password)
	{
		driver.findElement(loginUserName).sendKeys(username);
		driver.findElement(loginPassword).sendKeys(password);
	}
	
	public void loginClick()
	{
		driver.findElement(loginButton).click();
	}
	
	

}
