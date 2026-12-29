package saucedemo.test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import saucedemo.base.SauceDemoBaseClass;

public class SauceDemoHomeTest extends SauceDemoBaseClass{

	@Test(priority=1)
	public void prodTextVerification()
	{
		wait.until(ExpectedConditions.urlContains("inventory"));
		String text=home.getProductText();
		Assert.assertEquals(text, "Products","Text mismatch");
	}
	
	@Test(priority=2)
	public void buttonTextValidation()
	{
		String text=home.getButtonText();
		Assert.assertEquals(text, "Add to cart","Button text mismatch");
	}
	
	@Test (priority=3)
	public void addProducts()
	{
		home.getProductsList();
	}
	

}
