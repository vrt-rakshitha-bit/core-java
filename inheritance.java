package svpcet;

class A{
	void run() {
		System.out.println("hello");
	}
}
class B extends A
{
	void stop() {
		System.out.println("hi");
	}
}
class C extends B{
	void dance() {
		System.out.println("dancing");
	}
}
public class inheritance{
	public static void main(String args[]) {
		C c=new C();
		c.run();
		c.stop();
		c.dance();
	}
}