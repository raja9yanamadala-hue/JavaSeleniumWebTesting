package com.practice.coreJava;
class AB
{
	int a;
	AB(int a)
	{
		this.a=a;
	}
	
	void display()
	{
		System.out.println(this.a);
	}
}

public class ThisUsage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	int a = 10;
		
		AB v = new AB(12);
		
	v.display();

	}

}

