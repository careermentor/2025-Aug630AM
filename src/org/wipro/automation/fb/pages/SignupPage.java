package org.wipro.automation.fb.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.fb.utilitiesPkg.ReadConfigurationFiles;

public class SignupPage 
{

	WebDriver driver;
	
	public SignupPage(WebDriver driver) 
	{
		this.driver=driver;
	}

	public void click_createnewaccount_bttn() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigurationFiles.readelement("login_createnewaccount_xpath"))).click();
	}

	public void enter_firstname(String fname) throws Exception
	{
		driver.findElement(By.name(ReadConfigurationFiles.readelement("signup_firstname_name"))).sendKeys(fname);
	}
	
	public void enter_lastname(String lname) throws Exception
	{
		driver.findElement(By.name(ReadConfigurationFiles.readelement("signup_lastname_name"))).sendKeys(lname);
	}
	
	public void select_dob_day(String bday) throws Exception
	{
		Select dob_day = new Select(driver.findElement(By.name(ReadConfigurationFiles.readelement("signup_dob_day_name"))));
		dob_day.selectByVisibleText(bday);
	}
	
	public void click_gender_male()  throws Exception
	{
		driver.findElement(By.xpath(ReadConfigurationFiles.readelement("signup_gen_male_xpath"))).click();
	}
	
	/*
	//change this for signup page username
	public void enter_username(String uname) throws Exception
	{
		driver.findElement(By.id(ReadConfigurationFiles.readelement("login_username_id"))).sendKeys(uname);
	}
	
	//change this for signup page password
	public void enter_password(String pass) throws Exception
	{
		driver.findElement(By.name(ReadConfigurationFiles.readelement("login_password_name"))).sendKeys(pass);
	}
	
	//change this for signup page submit button
	public void click_loginbttn() throws Exception
	{
		driver.findElement(By.cssSelector(ReadConfigurationFiles.readelement("login_loginbttn_css"))).click();
	}
	*/
}
