package oopsConcepts;

public class CallDemoInterface implements DemoInterface
{

	
	public void m3() {
		System.out.println("this is M3");
	}

	
	public void m4() {
		System.out.println("this is M4");
	}

	public static void main(String[] args) {
		
		CallDemoInterface ci = new CallDemoInterface();
		ci.m3();
		ci.m4();
	}
	
}
