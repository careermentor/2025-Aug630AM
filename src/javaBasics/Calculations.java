package javaBasics;

public class Calculations 
{
	int a;
	
	public Calculations()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("Constructor sum of a&b: " + c);
	
	}
	
	
	public Calculations(int a, int b)
	{
		int c = a+b;
		System.out.println("constructor addition of a&b: " + c);
		
	}
	
	public Calculations(int a, float b)
	{
		float c = a+b;
		System.out.println("constructor addition of a&b: " + c);
		
	}
	
	public int sum()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		
		//float d = 20.5f;
		
		//String e = "java";
		
		System.out.println("sum of a&b: " + c);
		return c;
	
	}
	
	public int addition(int a, int b)
	{
		int c = a+b;
		System.out.println("addition of a&b: " + c);
		return c;
	}
	
	//40,50,60
	//int x = 40,50
	//x+60
	
	public static void main(String[] args) {
		
		Calculations cal1 = new Calculations();  //constructor will be called automatically
		
		Calculations cal2 = new Calculations(40,50);
		Calculations cal3 = new Calculations(40,50.5f);
		
		cal2.sum();
		
		cal2.addition(40,50);  //90
		//cal.addition(x, 60);
		
		cal1.main(20);
		
	}
	
	public static void main(int a) {
		
		System.out.println("this is main method but not able to execute from here");
		int b = a*a;
		System.out.println(b);
		
	}
	
	
}
