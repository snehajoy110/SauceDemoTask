package saucedemo.base;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import saucedemo.page.CheckoutPage;
import saucedemo.page.SauceDemoCartPage;
import saucedemo.page.SauceDemoHomePage;
import saucedemo.page.SauceDemoLoginPage;
import utility.ConfigReader;

public class SauceDemoBaseClass {
	
	public static WebDriver driver;
	public WebDriverWait wait;
	
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	public SauceDemoLoginPage login;
	public SauceDemoHomePage home;
	public SauceDemoCartPage cart;
	public CheckoutPage checkout;
	
	@BeforeTest
	public void setUp()
	{
		reporter=new ExtentSparkReporter("./Reports/myreport.html");//To set path for report generation
		reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("functional test");
		reporter.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows11");
		extent.setSystemInfo("testername", "sneha");
		extent.setSystemInfo("Browser Name", "chrome");
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");//diable notifications while testing
		options.addArguments("--incognito");//To run in incognito window
		
		driver=new ChromeDriver(options);
		driver.get(ConfigReader.getProperty("url"));
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void beforeMethod(Method method)
	{
		test=extent.createTest(method.getName());
		
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		login=new SauceDemoLoginPage(driver);
		home=new SauceDemoHomePage(driver);
		cart=new SauceDemoCartPage(driver);
		checkout=new CheckoutPage(driver);
	
	}
	
	@AfterMethod
	public void bowserClose(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,"test case failed is "+result.getName());
			test.log(Status.FAIL, "test case failed is "+result.getThrowable());
		
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is "+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is "+result.getName());
		}
	}
	
	@AfterTest
	public void tearDown()
	{
		extent.flush();
	}

}
