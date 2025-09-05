package org.xyz.autoproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstAutomation
{

	
	WebDriver driver;
	
	@BeforeMethod
	public void launchbrowser()
	{
		//WebDriver driver = new ChromeDriver();  //launch a chrome broswer
		
		driver= new EdgeDriver();  //launch a chrome broswer
		
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		
		
		
	}
	
	@AfterMethod
	public void closebrowser()
	{
		driver.close();
	}
	
	@Test
	public void signup_func()
	{
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
		
		Select dob_day = new Select(driver.findElement(By.name("birthday_day")));
		dob_day.selectByVisibleText("15");
		
		Select dob_month = new Select(driver.findElement(By.name("birthday_month")));
		dob_month.selectByVisibleText("Sep");
		/*
		dob_month.selectByIndex(5);
		dob_month.selectByContainsVisibleText("10");
		dob_month.selectByValue("7");
		
		dob_month.deselectByValue("7");
		dob_month.selectByValue("11");
		dob_month.deselectAll();
		*/
		
		
		
	}
	
	@Test
	public void login_func()
	{
		WebElement username_textbox = driver.findElement(By.id("email"));
		username_textbox.sendKeys("user1@gmail.com");
		username_textbox.clear();
		username_textbox.sendKeys("user2@gmail.com");
		
		//driver.findElement(By.name("pass")).sendKeys("pass12345");
		
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		
		
	}
}
