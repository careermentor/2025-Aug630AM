package org.xyz.autoproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleBrowserOperations
{

	
	WebDriver driver;
	
	@Test
	public void launchbrowser() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch a chrome broswer
		
		driver= new EdgeDriver();  //launch a chrome broswer
		
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		Thread.sleep(5000);
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);
		driver.navigate().forward();
		Thread.sleep(5000);
		driver.navigate().refresh();
		
		driver.close();
		driver.quit();
		
		
	}
}