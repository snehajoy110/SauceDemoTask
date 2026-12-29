package saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceDemoCartPage {
	
	WebDriver driver;
	By cart=By.xpath("//*[@id=\"shopping_cart_container\"]/a");
	By cartText=By.xpath("//*[@id=\"header_container\"]/div[2]/span");
	By checkoutButton=By.id("checkout");
	By continueShoppingBtn=By.id("continue-shopping");
	
	public SauceDemoCartPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickCart()
	{
		driver.findElement(cart).click();
	}
	
	public String cartTextVerification()
	{
		return driver.findElement(cartText).getText();
	}
	
	public String getCheckoutButtonText()
	{
		return driver.findElement(checkoutButton).getText();
	}
	
	public boolean shoppingButtonPresent()
	{
		return driver.findElement(continueShoppingBtn).isDisplayed();
	}
	
	

}
