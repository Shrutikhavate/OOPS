/*
Question:
Create a base class Animal with a method eat().
Then create two subclasses Dog and Cat which have their own methods bark() and meow().
In the main method, show that both Dog and Cat can use the eat() method.
 */

/*
| Expression                   | Returns                        | Example     |
| ---------------------------- | ------------------------------ | ----------- |
| `getClass()`                 | The object’s runtime class     | `class Dog` |
| `getClass().getName()`       | Full class name (with package) | `Oops.Dog`  |
| `getClass().getSimpleName()` | Only the class name            | `Dog`       |

 */
package Oops;
class Animal
{
	protected void eat()
	{
		System.out.println(getClass().getSimpleName()+" is eating");
	}
}
class Dog extends Animal
{
	protected void bark()
	{
		System.out.println("The Dog Barks.");
	}
}
class Cat extends Animal
{
	protected void meow()
	{
		System.out.println("The Cat meows.");
	}
}
public class Hierarhical 
{
	public static void main(String[]args)
	{
		Dog d=new Dog();
		d.eat();
		d.bark();
		Cat c=new Cat();
		c.eat();
		c.meow();
	}

}
