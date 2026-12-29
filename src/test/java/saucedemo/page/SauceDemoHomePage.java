package saucedemo.page;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class SauceDemoHomePage {
	
	WebDriver driver;
	By prodText=By.xpath("//*[@id=\"header_container\"]/div[2]/span");
	By addToCartBttonText=By.id("add-to-cart-sauce-labs-backpack");
	By productList=By.xpath("//button[@class='btn btn_primary btn_small btn_inventory ']");
		
	
	public SauceDemoHomePage(WebDriver driver) {
		this.driver = driver;
	}

	public String getProductText()
	{
		return driver.findElement(prodText).getText();
	}
	
	public String getButtonText()
	{
		return driver.findElement(addToCartBttonText).getText();
	}
	
	public void getProductsList()
	{
		
		List<WebElement> list=driver.findElements(productList);
		System.out.println(list.size());
		for(WebElement oneProduct:list)
		{
			oneProduct.click();
			
		}
	}
}


