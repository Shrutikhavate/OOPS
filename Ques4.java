/*
 * Create a base class Animal with a method sound().
	Derive classes Dog and Cat that override the sound() method.
 */
package Oops;
class Animals
{
	protected void sound()
	{
		System.out.println(getClass().getSimpleName()+" is animals sound");
	}
}
class Dogs extends Animals
{
	protected void sound()
	{
		System.out.println("Barking");
	}
}
class Cats extends Animals
{
	protected void sound()
	{
		System.out.println("Meowing");
	}
}
public class Ques4 
{
	public static void main(String[]args)
	{
		Dogs d=new Dogs();
		d.sound();
		Cats c=new Cats();
		c.sound();
	}

}
