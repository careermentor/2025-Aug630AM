package org.wipro.automation.fb.testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.wipro.automation.fb.basePkg.InitiateBrowser;
import org.wipro.automation.fb.datagenerator.TestDataGenerator;
import org.wipro.automation.fb.pages.SignupPage;

public class SignupScenario_DDF extends InitiateBrowser
{

	@Test(dataProvider = "signp_data", dataProviderClass=TestDataGenerator.class)
	public void tc002_validate_signup_functionality(String fisrtname, String lastname, String d_day) throws Exception
	{
		SignupPage sign = new SignupPage(driver);
		
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		sign.click_createnewaccount_bttn();
		
		Assert.assertEquals(driver.getTitle(), "Sign up for Facebook");
		
		sign.enter_firstname(fisrtname);
		sign.enter_lastname(lastname);
		sign.select_dob_day(d_day);
		sign.click_gender_male();
		
		
		Assert.assertEquals(driver.getTitle(), "Sign up for Facebook");
		
		//error message
		//Assert.assertEquals(driver.findElement(By.cssSelector("[class='_9ay7']")).getText(), "The password that you've entered is incorrect. ");
		
		//because "this.driver" is null
		//NullPointerException
	}
}
