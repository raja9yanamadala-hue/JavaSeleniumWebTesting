package com.practice.coreJava;

class Animal
{
	
	int a =10;
	void dispaly()
	{
		System.out.println("I am an animal");
	}
	
	
}

class Dog extends Animal
{
	int a =5;
	
	void dispaly()
	{
		System.out.println("I am a dog");
		
	}
	
	void displayMessage()
	{
		super.dispaly();
		System.out.println(super.a);
	}
}

public class SuperKeyWordUsage {
	
	public static void main(String args[])
	{
		
		Dog d = new Dog();
		
		d.displayMessage();
		
		
		
	}

}
