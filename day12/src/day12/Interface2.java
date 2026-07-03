package day12;
abstract  class animal
{
	 abstract void eat();
}
class Dogg extends animal
{
	void eat()
	{
		System.out.println("dog eat");
	}
}
interface pet
{
	void eat();
}
class cow extends animal implements pet
{
	 public void eat()
	{
		System.out.println("cow ");
	}
}

class Interface2 {
	public static void main(String args[])

{
		animal d=new Dogg();
		d.eat();
		pet c=new cow();
		c.eat();

}
}
