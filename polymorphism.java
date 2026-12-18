package svpcet;
class animals{
	void sound() {
		System.out.println("Animals makes sound");
		}
}
class dogs extends animals  {
	@Override
	void sound() {
		System.out.println("Dog barks");		
	}
}
class cats extends animals {
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}
public class polymorphism {
	public static void main(String[] args) {
		animals a;
		a = new dogs();
		a.sound();
		a = new cats();
		a.sound();
	}

}