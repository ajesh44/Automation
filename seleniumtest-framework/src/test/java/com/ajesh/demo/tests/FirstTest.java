package com.ajesh.demo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.ajesh.demo.base.Browser;
import com.ajesh.demo.pages.AutomationPracticePage;
import com.ajesh.demo.utils.Utility;

public class FirstTest extends Browser {
	
	public WebDriver driver;
	public AutomationPracticePage automationPracticePage;
	
	@Parameters({"browser"})
	@BeforeMethod
	public  void launchBrowser(@Optional("chrome") String browserName)
	{
		driver = Browser.launch("chrome");
		
		automationPracticePage = new AutomationPracticePage(driver);
		
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	
	@Test
	public  void firstTest()
	{
		
		
		automationPracticePage.enterName();
		automationPracticePage.enterEmail();
		
		
		
		String value = Utility.fetchDataFromExcel("Ajesh",0,0);
		System.out.println(value);
		
	}
	
	@AfterMethod
	public  void closeBrowser()
	{
		driver.quit();
	}

}
