package com.ajesh.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutomationPracticePage {
	
	private WebDriver driver;
	
	@FindBy(xpath="//input[@id='name']")
	private WebElement enterName;
	
	@FindBy(xpath="//input[@id='email']")
	private WebElement enterEmail;
	
	
	
	
	public AutomationPracticePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterName()
	{
		enterName.sendKeys("Ajesh");
	}
	
	public void enterEmail()
	{	
		enterEmail.sendKeys("ajeshmali7@gmail.com");
	}

}
