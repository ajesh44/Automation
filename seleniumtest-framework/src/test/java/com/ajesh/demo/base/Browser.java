package com.ajesh.demo.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Browser {
	
	public static WebDriver launch(String browserName)
	{
		switch(browserName.toLowerCase())
		{
		   case "firefox":
			   WebDriverManager.firefoxdriver().setup();
			   return new FirefoxDriver();
		   case "edge":
			   WebDriverManager.edgedriver().setup();
			   return new EdgeDriver();
		   case "chrome":
		   default:
			    WebDriverManager.chromedriver().setup();
			    return new ChromeDriver();
			   
		}
	
	}

}
