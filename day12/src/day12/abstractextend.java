package day12;
abstract class comp
{
	void display()
	{
		System.out.println("comp");
	}
}
abstract class lap extends comp
{
	void display()
	{
		super.display();
		System.out.println("lap");
		
	}
}
class vivo extends lap
{
	void display()
	{
		System.out.println("vivo");
	}
}
class desk extends comp
{
	void display()
	{
		System.out.println("desk");
	}
}
public class abstractextend {
	public static void main(String args[])
	{
		lap a=new vivo();
		comp b=new desk();
				a.display();
		b.display();
		
		
	}

}
