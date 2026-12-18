package svpcet;
 interface animal1{
	void sound();
	void eat();
 }
	class dog1 implements animal1{
		public void sound() {
			System.out.println("dog barks");
	}
	public void eat() {
		System.out.println("dog eats biriyani");
	}
	}
	public class interfaceabstraction{
		public static void main(String args[]) {
			dog1 d=new dog1();
			d.sound();
			d.eat();
		}
	}


