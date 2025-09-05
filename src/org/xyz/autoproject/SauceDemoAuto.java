package org.xyz.autoproject;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SauceDemoAuto 
{
	WebDriver driver;

	@Test(enabled=true)
	public void handle_frames() throws Exception
	{
		driver = new EdgeDriver();
		
		driver.get("https://demoqa.com/frames");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());	
		
		CaptureScreens.testresults(driver,"handle_frames");
	
	}
	
	
	@Test(enabled=true)
	public void handle_alerts() throws Exception
	{
		driver = new EdgeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.className("signin-btn")).click();
		
		driver.switchTo().alert().accept();
		
		CaptureScreens.testresults(driver,"handle_alerts");
	}
	
	
	@Test(enabled=false)
	public void dragndrop()
	{
		driver = new EdgeDriver();
		
		driver.get("https://the-internet.herokuapp.com/drag_and_drop");
		
		Actions act = new Actions(driver);
		
		WebElement a = driver.findElement(By.cssSelector("[id='column-a']"));
		WebElement b = driver.findElement(By.cssSelector("[id='column-b']"));
		
		act.dragAndDrop(a, b).perform();
	}
	
	
	
	@Test(enabled=false)
	public void validate_mouse()
	{
		driver = new EdgeDriver();
		
		driver.get("https://www.mphasis.com/home.html");
	
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		//act.doubleClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		//act.contextClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> winsid = driver.getWindowHandles();
		System.out.println(winsid);
		Iterator<String> itr = winsid.iterator();  
		String win1 = itr.next();
		String win2 = itr.next();
		
		driver.switchTo().window(win2);
	}
	
	
	@Test(enabled=false)
	public void validate_keyboard()
	{
		driver = new EdgeDriver();
		
		driver.get("https://www.facebook.com/");
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		//act.sendKeys("user1").perform();
		
	//	act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
		//act.sendKeys(Keys.TAB).perform();
		//act.sendKeys("pass1234").perform();
		//act.sendKeys(Keys.ENTER).perform();
		
		
		
		
	}
	
	@Test(enabled=false)
	public void validate_explicitwait()
	{
		driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dynamic_loading");
		
		driver.findElement(By.xpath("//a[text()='Example 1: Element on page that is hidden']")).click();
		
		driver.findElement(By.xpath("//button[text()='Start']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath("//h4[text()='Hello World!']")), "Hello World!"));
		
		System.out.println(driver.findElement(By.xpath("//h4[text()='Hello World!']")).getText());
		
	}
	
	
	@Test(enabled=false)
	public void validate_productPage()
	{
		driver = new EdgeDriver();
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");

        WebElement loginBtn = driver.findElement(By.id("login-button"));
        loginBtn.click();
        
        
        
        System.out.println(driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).getText());
		
	}
	
}
