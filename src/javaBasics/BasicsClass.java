package javaBasics;

 public class BasicsClass 
{
	 //global variable
	 
	int a = 20;

	Object[] f = {20,30,40};
	 
	float b = 10.5f;
	char c = 'X';
	String d = "Java";
	boolean e = false;
	
	public String loc = "India";
	
	 public void printdata()
	{
		 //local variable
		int a=10;  //constant
		a=30;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
	}
	
	 public void myloc()
	{
		System.out.println(loc);
		System.out.println(b);
		System.out.println(a);
	}

	public static void main(String[] args) 
	{
		System.out.println("this is main method");

		BasicsClass abc = new BasicsClass();  //object of the class (abc)
		
		abc.printdata();
		
		abc.myloc();
		
		System.out.println(abc.loc);
		System.out.println(abc.a);
	}
	

}