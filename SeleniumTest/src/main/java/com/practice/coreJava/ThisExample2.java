package com.practice.coreJava;


class Example {
    Example() {
        this(100); // Calls the parameterized constructor
        System.out.println("Default constructor");
    }

    Example(int x) {
        System.out.println("Parameterized constructor: " + x);
    }
}

public class ThisExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Example obj = new Example();
	}

}
