package oopsConcepts;

public class QA2 implements QA1I 
{
	
	int x = 100;
	
	public void printValuesX()
	{
		final int x = 200;
		//x=300;
		System.out.println(x);  //200
		
		System.out.println(this.x);  //100
		
		//System.out.println(super.x);  //500
		
		
		//super.sum(20, 30);
	}
	

	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("this is sum of a&b: " + c);
		
		System.out.println(x);  //100
	}
	
	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("this is subs of a&b: " + c);
	}
	
	public static void main(String[] args) 
	{
	
		QA2 q2 = new QA2();
		q2.subs(30, 50);
		q2.sum(30, 40);
		
		q2.printValuesX();
		q2.qa1im();
	
	}


	
	public void qa1im() {
		System.out.println("this is QA1I method");
		
	}
	
}
