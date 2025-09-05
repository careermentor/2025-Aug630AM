package oopsConcepts;

public class QA4 extends QA2 implements QA3I
{
	
		public void div(int a, int b)
	{
		int c = a/b;
		System.out.println("this is division of a&b: " + c);
	}
	
	public static void main(String[] args) 
	{
	
		QA4 q4 = new QA4();
		
		q4.div(40, 20);
		//q4..mul(30, 40);
		q4.subs(30, 50);
		
		//QA1 q21 = new QA1();
		q4.sum(30, 40);
		
		//System.out.println(q4.x);
		q4.qa3im();
		q4.qa1im();
		
	}

	
	public void qa3im() {
		System.out.println("this is QA3I method");
		
	}
	
}
