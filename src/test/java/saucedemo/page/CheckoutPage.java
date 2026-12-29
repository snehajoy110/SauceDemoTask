package saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	
	WebDriver driver;
	By checkoutBtn=By.id("checkout");
	By cancelBtn=By.id("cancel");
	By continueBtn=By.id("continue");
	By firstName=By.id("first-name");
	By lastName=By.id("last-name");
	By zipcode=By.id("postal-code");
	By finishBtn=By.id("finish");

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickCheckout()
	{
		driver.findElement(checkoutBtn).click();
	}
	public String getCheckoutText()
	{
		String text=driver.getPageSource();
		return text;
		
	}
	public boolean cancelButtonDisplayed()
	{
		return driver.findElement(cancelBtn).isDisplayed();
	}
	public boolean continueButtonDisplayed()
	{
		return driver.findElement(continueBtn).isDisplayed();
	}
	public void setValues(String fname,String lname,String zip)
	{
		driver.findElement(firstName).sendKeys(fname);
		driver.findElement(lastName).sendKeys(lname);
		driver.findElement(zipcode).sendKeys("zip");
	}
	public void continueBtnClick()
	{
		driver.findElement(continueBtn).click();
	}
	public void finishBtnClick()
	{
		driver.findElement(finishBtn).click();
	}
	
	

}
