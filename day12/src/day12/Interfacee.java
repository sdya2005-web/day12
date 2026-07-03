package day12;
interface animali
{
	void makesound();
	void sleep();
}
class Dog implements animali
{
	 public void makesound()
	{
		System.out.println("dog bow bow");
	}
	public void sleep()
	{
		System.out.println("dog sleeping");
	}
}
class cat implements animali
{
	public void makesound()
	{
		System.out.println("cat bow bow");
	}
	public void sleep()
	{
		System.out.println("cat sleeping");
	}
}

public class Interfacee {
	public static void main(String args[])
	{
		animali d=new Dog();
		d.makesound();
		d.sleep();
		animali c=new cat();
		c.makesound();
		c.sleep();
	}

}
