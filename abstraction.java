package svpcet;
abstract class animal{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating")	;
		}
}
	class dog extends animal{
		@Override
		void sound(){
			System.out.println("dog barks");
			
		}
	}
	class cat extends animal{
		@Override
		void sound() {
			System.out.println("cat meows");
		}
	}
	public class abstraction{
		public static void main(String args[]) {
			dog d=new dog();
			d.sound();
			cat c=new cat();
			c.sound();
		}
	}
