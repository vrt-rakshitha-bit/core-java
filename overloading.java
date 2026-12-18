package svpcet;

public class overloading {
	static void overloading1j() {
		System.out.println("hello");
	}
	static void overloading1(int a , int b) {
		System.out.println("hi");
		
	}
	static void overloading1(int d, float c) {
		System.out.println("bye");
	}
	public static void main(String args[]) {
	   
	    overloading1(10,20);
	    overloading1(10,20f);
	}

}
