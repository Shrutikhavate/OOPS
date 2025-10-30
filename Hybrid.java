/*
Question:
Create an interface A with method show(),
and two classes B and C that implement it.
Then create class D that extends B and implements C.
Demonstrate method calls to show hybrid inheritance.

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
Here’s where hybrid inheritance comes in:

D inherits from B → (class inheritance ✅)
D implements interface C → (interface implementation ✅)
So, D is mixing both — that’s why it’s hybrid inheritance 🌿

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


 */
package Oops;

interface A
{
	void show();
}
class B implements A
{
	public void show()
	{
		System.out.println("Hi from B");
	}
}
interface C
{
	void display();
}
class D extends B implements C
{
	public void display() 
	{
	      System.out.println("Hi from C interface (implemented in D)");
	}
	public void show()
	{
		System.out.println("Hi from D");
	}
}

public class Hybrid 
{
	public static void main(String[]args)
	{
		D d=new D();
		d.show();
		d.display();
	}

}
