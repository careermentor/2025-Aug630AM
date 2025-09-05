package org.wipro.automation.fb.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.wipro.automation.fb.basePkg.InitiateBrowser;
import org.wipro.automation.fb.pages.LoginPage_PF;

public class LoginScenario extends InitiateBrowser
{

	@Test
	public void tc001_validate_login_functionality() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		login.enter_username("user1");
		login.enter_password("pass1234");
		login.click_loginbttn();
		
		Assert.assertEquals(driver.getTitle(), "Facebook");
		
		//error message
		Assert.assertEquals(driver.findElement(By.cssSelector("[class='_9ay7']")).getText(), "The password that you've entered is incorrect. ");
		
		//because "this.driver" is null
		//NullPointerException
	}
}
