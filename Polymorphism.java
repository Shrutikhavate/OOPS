/*
 🧠 What is Polymorphism?
👉 The word polymorphism means "many forms".
In Java, polymorphism allows one action or method to behave differently based on the object that is calling it.


🌿 Types of Polymorphism
There are two types:
1. Compile-time Polymorphism (Static)

→ Achieved using Method Overloading

2. Runtime Polymorphism (Dynamic)

→ Achieved using Method Overriding


⚙️ 1. Compile-time Polymorphism (Method Overloading)

📘 Definition:
When multiple methods have the same name but different parameters (type or number),
 Java decides which one to call at compile time.
 class Calculator 
 {
    void add(int a, int b) 
    {
        System.out.println("Sum (int): " + (a + b));
    }

    void add(double a, double b) 
    {
        System.out.println("Sum (double): " + (a + b));
    }
}

public class Demo 
{
    public static void main(String[] args) 
    {
        Calculator c = new Calculator();
        c.add(5, 10);       // calls add(int, int)
        c.add(5.5, 3.2);    // calls add(double, double)
    }
}



💼 Real-life Example of Compile-time Polymorphism
🧠 Concept Reminder:

Compile-time polymorphism = same action, but different ways to perform it, based on inputs.
It’s decided by the compiler (not at runtime).

🎯 Example: “Print” Button in a Computer

Think about the Print function on your computer.

🖨️ You can:

Print a text file

Print a PDF

Print a photo

All use the same action — “print”,
but the system internally handles it differently depending on what’s passed (type of file).

REMEMBER 
2 methods mdhe kahi tari differentiating factor pahije jr ekala void asel tr dusra int asu shkte or else
parameters alag thevayche.

METHOD VS FUCNTION
All methods are functions, but not all functions are methods.
(Because methods belong to classes, functions don’t.)
*/