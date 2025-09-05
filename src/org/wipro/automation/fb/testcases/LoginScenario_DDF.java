package org.wipro.automation.fb.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.fb.basePkg.InitiateBrowser;
import org.wipro.automation.fb.datagenerator.TestDataGenerator;
import org.wipro.automation.fb.pages.LoginPage_PF;

public class LoginScenario_DDF extends InitiateBrowser
{

	@Test(dataProvider = "login_data", dataProviderClass=TestDataGenerator.class)
	public void tc001_validate_login_functionality(String username, String password) throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		login.enter_username(username);
		login.enter_password(password);
		//login.click_loginbttn();
		
	//	Assert.assertEquals(driver.getTitle(), "Facebook");
		
		//error message
		//Assert.assertEquals(driver.findElement(By.cssSelector("[class='_9ay7']")).getText(), "The password that you've entered is incorrect. ");
		
		//because "this.driver" is null
		//NullPointerException
	}
	
	
	
}
