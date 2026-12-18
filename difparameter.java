package svpcet;

class Calculators{
void add(int a) {
	System.out.println(a);
}
void add(float a,float b) {
	System.out.println(a+b);
}
void add(double a, double b, double c) {
	System.out.println(a+b+c);
}

public class difparameters {
	public static void main(String args[])	{
		Calculators c= new Calculators();
	    c.add(10);
	    c.add(10f,20f);
	    c.add(10l,20l,30l);
	}
}
}