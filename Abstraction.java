/*
 🧠 Think like this:

Abstract class = a partial implementation
(Some methods ready, some to be completed by child classes)

Interface = a promise
(Child class must write all the methods — “I promise I’ll do this”)

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
💡 Real-Life Example
🧱 Abstract Class Example

abstract class Animal 
{
    abstract void sound(); // to be defined by subclasses
    void eat() 
    {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal 
{
    void sound() 
    {
        System.out.println("Dog barks");
    }
}

public class Main 
{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();   // common method from Animal
        d.sound(); // overridden method
    }
}


➡️ Animal provides a base for all animals.
Every animal must have a sound(), but eat() is common.

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


⚙️ Interface Example
interface Flyable 
{
    void fly();
}
interface Swimmable 
{
    void swim();
}

class Duck implements Flyable, Swimmable 
{
    public void fly() 
    { 
    	System.out.println("Duck flies"); 
    }
    public void swim() 
    { 
    	System.out.println("Duck swims"); 
    }
}


➡️ Duck promises to implement both behaviors.

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

🎯 Quick One-Line Difference:

Abstract class = "is-a" relationship with shared logic.

Interface = "can-do" relationship (ability/behavior).

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 */

