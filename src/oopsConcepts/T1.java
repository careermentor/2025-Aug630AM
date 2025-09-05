package oopsConcepts;

public class T1 extends DemoAbsClass
{

	
	public void m2() {
		System.out.println("this is my password");
		
	}

	public static void main(String[] args) {
		T1 t1 = new T1();
		t1.m1();
		t1.m2();
		
		
		DemoStaticKeyword.printValX();
		
		System.out.println(DemoStaticKeyword.loc);
	}
	
}
