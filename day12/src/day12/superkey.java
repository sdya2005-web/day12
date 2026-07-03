package day12;
class A
{
	String name="santhosh";
	void display()
	{
		System.out.println("hii");
	}
}
class B extends A
{
	void display()
	{
		super.display();
		System.out.println("hello");
		System.out.println(super.name);
		
	}
	
	
}
public class superkey {
	public static void main(String args[])
	{
		B b=new B();
		b.display();
	}

}
