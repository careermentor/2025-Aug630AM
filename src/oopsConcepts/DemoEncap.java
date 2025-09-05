package oopsConcepts;

public class DemoEncap 
{

	private String myphone = "7799678965";
	
	
	public String getMyphone() 
	{
		return myphone;
	}



	public void setMyphone(String myphone) 
	{
		this.myphone = myphone;
	}



	String name = "John";
	
	
	
	public static void main(String[] args)
	{
	
		DemoEncap de = new DemoEncap();
		System.out.println("this is my phone number: " + de.getMyphone());
		
	}
	
}
