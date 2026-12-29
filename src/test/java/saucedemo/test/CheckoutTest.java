package saucedemo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import saucedemo.base.SauceDemoBaseClass;

public class CheckoutTest extends SauceDemoBaseClass{
	
	@Test(priority=1)
	public void checkoutButtonClick()
	{
		checkout.clickCheckout();
	}
	
	@Test(priority=2)
	public void validateText()
	{
		String text=checkout.getCheckoutText();
		Assert.assertTrue(text.contains("Checkout: Your Information"),"Text is not present");
		
	}
	@Test(priority=3)
	public void displayButton()
	{
		Assert.assertTrue(checkout.continueButtonDisplayed(),"Continue button is not displayed");
		Assert.assertTrue(checkout.cancelButtonDisplayed(),"cancel button is not displayed");
		
	}
	
	
	@Test(priority=4)
	public void continueCheckout()
	{
		checkout.setValues("Sneha", "Joy", "12345");
		checkout.continueBtnClick();
		checkout.finishBtnClick();
	
	}
	

}
