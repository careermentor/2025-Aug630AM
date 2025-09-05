package org.xyz.autoproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchData_Compare
{

	
	WebDriver driver;
	
	@Test
	public void uo() throws Exception
	{
	
		driver= new ChromeDriver();  //launch a chrome broswer
		
		driver.get("https://api.universalparks.com/oidc/Account/Login");
		
		Assert.assertEquals(driver.findElement(By.id("RememberLogin")).isSelected(), false);
	}
	
	@Test(enabled=false)
	public void facebook() throws Exception
	{
	
		driver= new EdgeDriver();  //launch a chrome broswer
		
		driver.get("https://www.facebook.com/");
		
		String act_page_title_login = driver.getTitle();
		
		Assert.assertEquals(act_page_title_login, "Facebook – log in or sign up");
		
		
		
		Assert.assertEquals(driver.findElement(By.id("email")).getDomAttribute("placeholder"), "Email address or phone number");
		
		Assert.assertEquals(driver.findElement(By.name("login")).getText(), "Log in");
		
		
		System.out.println(driver.findElement(By.name("login")).getLocation());
		
		//.out.println(driver.findElement(By.name("login")).isEnabled());
		
		//System.out.println(driver.findElement(By.name("login")).isDisplayed());
		
		System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Facebook helps')]")).isEnabled());
		
		System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Facebook helps')]")).isDisplayed());
	
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		Assert.assertEquals(driver.getTitle(), "Sign up for Facebook");
		
		//System.out.println(driver.getPageSource());
		
	}
	
	
	@Test(enabled=false)
	public void saucedemo() throws Exception
	{
	
		driver= new EdgeDriver();  //launch a chrome broswer
		
		driver.get("https://www.saucedemo.com/");

		String actloginPage = driver.getCurrentUrl();
		
		Assert.assertEquals(actloginPage, "https://www.saucedemo.com");
		
		
		
	}
}