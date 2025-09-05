package javaBasics;

import java.io.File;

import java.io.FileReader;
import java.util.Properties;

public class FileHandling 
{
	
	
	
	public static void readpropfile() throws Exception
	{
		//File f = new File("./Data/config.properties");  //file connection
		
		FileReader fr = new FileReader("./Data/config.properties");
	
		Properties prop = new Properties();
		
		prop.load(fr);
		
		System.out.println(prop.get("name"));
		System.out.println(prop.get("url"));
		
	}
	
	
	public static void readtextdata() throws Exception
	{
		File f = new File("./Data/scrum.txt");  //file connection
		
		FileReader fr = new FileReader(f);
		
		int r = fr.read();
		
		while(r!=-1)
		{
			System.out.print((char)r);
			r = fr.read();
		}
		
	}
	
	public static void main(String[] args) throws Exception {
		readpropfile();
	}
	
}
