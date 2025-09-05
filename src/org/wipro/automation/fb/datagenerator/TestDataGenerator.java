package org.wipro.automation.fb.datagenerator;

import org.testng.annotations.DataProvider;

public class TestDataGenerator 
{

	@DataProvider(name="login_data")
	public Object[][] testdata1()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};  //1-d array
		Object[][] data3 = {{"user1","pass1"},{"user2","pass2"},{"user3","pass3"}};  //2-d array
		return data3;
	}
	
	@DataProvider(name="signp_data")
	public Object[][] testdata2()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};  //1-d array
		Object[][] data3 = {{"John","Lee","15"},{"Neena","Lex","16"},{"Alex","Jet","17"}};  //2-d array
		return data3;
	}
	
}
