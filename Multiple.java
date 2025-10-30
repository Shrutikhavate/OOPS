/*
Question:
Create two interfaces Printable and Showable, each having one method.
Create a class Display that implements both interfaces and define both methods.
Call both methods from the main class.
 
package Oops;

interface Printable
{
	
	void print();
}
interface Showable
{
	
	void show();
}
class Display implements Printable,Showable
{
	public void print()
	{
		System.out.println("Printable");
	}
	public void show()
	{
		System.out.println("Showable");
	}
	
}
public class Multiple 
{
	public static void main(String[]args)
	{
		Display d=new Display();
		d.print();
		d.show();
	}

} */
/* i know the concepts are not yet clear but trust me now they will be 

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 
 🌼 1. First — what is an interface?
               An interface is like a contract or promise.
               It says “Any class that signs this contract must write the code for these methods.”
Example 👇
interface Printable 
{
    void print();
}
📝 Means:
“Whoever implements Printable must define what print() actually does.”

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


🌼 2. Then why not just use classes?

Because Java doesn’t support multiple inheritance using classes.
👉 You can’t do this:

class A {}
class B {}
class C extends A, B {} // ❌ Not allowed in Java

Java avoids this because it creates ambiguity (if both A and B have same method name).

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


🌼 3. So how does Java solve this problem?

👉 By using interfaces!

You can do:

interface A 
{ 
	void methodA(); 
}
interface B 
{ 
	void methodB(); 
}
class C implements A, B 
{
    public void methodA() 
    { 
    ... 
    }
    public void methodB() 
    { 
    ... 
    }
}
✅ This is allowed — now you can have multiple inheritance of behavior, safely. 

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
🎮 Imagine this situation:

You have different types of devices —
🖥️ TV
🧊 AC
💡 Light

Now — you want to control all of them with one remote.
But each company makes devices in its own way — so how will your remote know what buttons to send? 🤔

That’s where interface comes in!

NOTE the below code isnt multiple inheritance it is interfaces
below is a hieracrchical inhertance 
*/

package Oops;

interface Control
{
	void turnOn();
	void turnOff();
}
class TV implements Control
{
	public void turnOn()
	{
		System.out.println("TV is ON 📺");
	}
	public void turnOff()
	{
		System.out.println("TV is OFF");
	}
}
class AC implements Control 
{
    public void turnOn() 
    {
    	System.out.println("AC started cooling ❄️"); 
    }
    public void turnOff() 
    { 
    	System.out.println("AC stopped"); 
    }
}
class Light implements Control 
{
    public void turnOn() 
    { 
    	System.out.println("Light is glowing 💡"); 
    }
    public void turnOff() 
    { 
    	System.out.println("Light turned off"); 
    }
}
public class Multiple
{
	public static void main(String[]args)
	{
		TV t=new TV();
		t.turnOn();
		t.turnOff();
		System.out.println();
		AC a=new AC();
		a.turnOn();
		a.turnOff();
		System.out.println();
		Light l=new Light();
		l.turnOn();
		l.turnOff();
		System.out.println();
		
		
	}
}
