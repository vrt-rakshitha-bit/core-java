package svpcet;
import java.util.Scanner;
public class greatestnumbers {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 3 numbers:");
		
		System.out.println("enter a value:");
		int a=sc.nextInt();
		System.out.println("enter b value:");
		int b=sc.nextInt();
		if(a>b) {
			System.out.println("a is greater");
		}
		else {
			System.out.println("b is greater");
		}
		sc.close();
		}
	}
	

