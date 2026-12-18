package svpcet;
interface Calculator {
    void addition(int a, int b);
    void subtraction(int a, int b);
    void multiplication(int a, int b);
    void division(int a, int b);
}

class MyCalculator implements Calculator {

    public void addition(int a,int b) {
        System.out.println("Addition: " + (a+b));
    }

    public void subtraction(int a, int b) {
        System.out.println("Subtraction: " + (a-b));
    }

    public void multiplication(int a, int b) {
        System.out.println("Multiplication: " + (a*b));
    }

    public void division(int a, int b) {
        System.out.println("Division: " + (a/b));
    }
}

public class calculators {
    public static void main(String[] args) {

        MyCalculator x= new MyCalculator();

        x.addition(20, 10);
        x.subtraction(20, 10);
        x.multiplication(20, 10);
        x.division(20, 10);
    }
}
