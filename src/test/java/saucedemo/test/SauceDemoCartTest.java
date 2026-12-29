package saucedemo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import saucedemo.base.SauceDemoBaseClass;

public class SauceDemoCartTest extends SauceDemoBaseClass{
	
	@Test(priority=1)
	public void clickCartIcon()
	{
		cart.clickCart();
	}
	
	@Test(priority=2)
	public void validateTextCart()
	{
		String text=cart.cartTextVerification();
		Assert.assertEquals(text, "Your Cart","Text mismatch");
	}
	
	@Test(priority=3)
	public void checkoutTextVerification()
	{
		String buttonText=cart.getCheckoutButtonText();
		Assert.assertEquals(buttonText, "Checkout","Mismatch button text");
	}
	
	@Test(priority=4)
	public void buttonPresent()
	{
		Assert.assertTrue(cart.shoppingButtonPresent()); 
	}
	

}
