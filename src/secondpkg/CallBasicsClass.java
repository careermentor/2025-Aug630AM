package secondpkg;

import javaBasics.BasicsClass;

public class CallBasicsClass 
{

	
	public static void main(String[] args) 
	{
		BasicsClass abc = new BasicsClass();  //object of the class (abc)
		
		abc.printdata();
		
		abc.myloc();
		
		System.out.println(abc.loc);
	}
	
}
