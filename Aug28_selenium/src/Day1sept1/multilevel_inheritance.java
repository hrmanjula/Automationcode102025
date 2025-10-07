package Day1sept1;

class A
{
	int a=10;
	void m1()
	{
		System.out.println(a);
	}
	class B extends A
	{
		int b=20;
		void m2()
		{
			System.out.println(b);
		}
		class C extends B
		{
			int c=30;
			void m3()
			{
				System.out.println(c);
			}
	
	
	
}

public class multilevel_inheritance {

	public static void main(String[] args) {
		C obj =new C();
		obj.m1();
		obj.m2();
		obj.m3();

	}

}
