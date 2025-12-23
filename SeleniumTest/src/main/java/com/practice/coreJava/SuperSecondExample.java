package com.practice.coreJava;

class A {

	A(String name) {
		System.out.println("Super class constructor");

	}
}

class B extends A {

	B(String name) {

		super(name);
		System.out.println("chiled class constructor");
	}
}

public class SuperSecondExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		B b = new B("gopal");

	}

}
