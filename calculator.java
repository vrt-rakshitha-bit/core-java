package svpcet;

class Method{
void add(int a) {
	System.out.println(a);
}
void add(int a,int b) {
	System.out.println(a+b);
}
void add(int a, int b, int c) {
	System.out.println(a+b+c);
}

public class Calculator{
	public static void main(String args[])	{
		Method c= new Method();
	    c.add(10);
	    c.add(10,20);
	    c.add(10,20,30);
	}
}
}

