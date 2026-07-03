package day12;
abstract class phone{
	abstract void display();
}
class android extends phone
{
	void display()
	{
		System.out.println("vivo");
	}
}
class iphone extends phone
{
	void display()
	{
		System.out.println("iphone7");
	}
}
public class abstractclass {
	public static void main(String args[])
	{
		phone android=new android();
		phone iphone=new iphone();
		android.display();
		iphone.display();
	}

}
