/*
2️.Multilevel Inheritance
Question:
Create three classes — Vehicle, Car, and ElectricCar.
Each class should have one unique method.
Demonstrate how the child class (ElectricCar) can access methods from all parent classes.
 */


package Oops;
class Vehicle
{
	protected
		int wheels;
		String nm;
	Vehicle(String nm,int wheels)
	{
		this.nm=nm;
		this.wheels=wheels;
	}
	public void display1()
	{
		System.out.print("Name:"+nm+" | "+"Wheels:"+wheels);
	}
}
class Car extends Vehicle
{
	protected
	String brand;
	Car(String nm,int wheels,String brand)
	{
		super(nm,wheels);
		this.brand=brand;
	}
	public void display2()
	{
		System.out.print(" | "+"Company:"+brand);
	}
}
class ElectricCar extends Car
{
	protected
	float batteryPower;
	ElectricCar(String nm,int wheels,String brand,float batteryPower)
	{
		super(nm,wheels,brand);
		this.batteryPower=batteryPower;
	}
	public void display3()
	{
		System.out.print(" | "+"BatteryPower of EC:"+batteryPower+"KW");
	}
}
public class Multilevel 
{
	public static void main(String[]args)
	{
		ElectricCar e=new ElectricCar("Punto",4,"Hyundai",(float)45.4);
		e.display1();
		e.display2();
		e.display3();
	}
}
