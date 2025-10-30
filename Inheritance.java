/*
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

 🌿 What is Inheritance?
Inheritance in Java is the process where one class (child/subclass) can use the properties and methods of 
another class (parent/superclass).
It helps in code reusability and makes programs easier to maintain and extend.

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

🧩 Types of Inheritance in Java

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

1. Single Inheritance

➡ One child class inherits from one parent class.
class Parent {}
class Child extends Parent {}

🧠 Example:
Student inherits from Person.

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

2. Multilevel Inheritance

➡ A class inherits from another class, which itself is inherited from another.
class Grandparent {}
class Parent extends Grandparent {}
class Child extends Parent {}

🧠 Example:
CollegeStudent → Student → Person.
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

3. Hierarchical Inheritance

➡ Multiple classes inherit from the same parent class.
class Parent {}
class Child1 extends Parent {}
class Child2 extends Parent {}

🧠 Example:
Dog, Cat, Horse — all inherit from Animal.
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

4. Multiple Inheritance (NOT DIRECTLY ALLOWED)

➡ One class cannot inherit from two classes at the same time in Java.

❌ This causes ambiguity (if both parents have same method).

✅ But you can achieve it using interfaces.

interface A 
{
    void show();
}
interface B 
{
    void display();
}
class C implements A, B 
{
    public void show() 
    { 
    System.out.println("From A"); 
    }
    public void display() 
    {
     System.out.println("From B"); 
    }
}
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

🔁 “super” Keyword in Inheritance

Used to:

Call parent class constructor.

Access parent class method.

Access parent class variable.

Example:

class Animal {
    String color = "white";
}
class Dog extends Animal {
    String color = "black";
    void printColor() {
        System.out.println(super.color); // white (parent’s variable)
        System.out.println(color);        // black (child’s variable)
    }
}
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

⚙️ Method Overriding (Runtime Polymorphism)

Child class can redefine a parent class method.

class Animal {
    void sound() { System.out.println("Animal sound"); }
}
class Dog extends Animal {
    void sound() { System.out.println("Bark"); } // overriding
}


🟢 Output:

Bark

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

🚫 Access Modifiers in Inheritance
Modifier	Accessible in subclass (same package)?	Accessible in subclass (different package)?
private	❌ No	❌ No
default	✅ Yes	❌ No
protected	✅ Yes	✅ Yes
public	✅ Yes	✅ Yes

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

⚠️ Important Points

Constructors are not inherited, but can be called using super().

Private members are not accessible in child class.

Java supports only single inheritance (for classes).

Inheritance always creates an "is-a" relationship.
Example: Dog is an Animal.
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

 */

