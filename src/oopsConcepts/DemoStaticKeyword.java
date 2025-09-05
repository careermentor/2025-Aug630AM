package oopsConcepts;

public class DemoStaticKeyword 
{

	static int x = 100;
	
	static String loc = "India";
	
	public static void printValX()
	{
		
		System.out.println(x);
	}
	
	public void m2()
	{
		System.out.println(loc);
	}
	
	public static void main(String[] args) 
	{
	
		DemoStaticKeyword ds = new DemoStaticKeyword();
		//ds.printValX();
		
		printValX();
		
		System.out.println(loc);
		
		ds.m2();
		
	}
}
