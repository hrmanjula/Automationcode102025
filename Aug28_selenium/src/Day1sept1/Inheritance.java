package Day1sept1;

import Day1sept1.C.B;

class A
{
	int m=10;
	void m1() {
		System.out.println(m);
	}

	class B extends A
	{
		int n=20;
		void m2() {
			System.out.println(n);
		}
}
 
 
}

public class Inheritance {

	public static void main(String[] args) 
	{
		B obB=new B();
		obB.m1();
		obB.m1();
		 
		 
		
		

	}

}
