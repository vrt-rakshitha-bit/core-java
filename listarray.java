package svpcet;

import java.util.*;
public class listarray{
	public static void main(String args[]) {
		ArrayList<String> s=new ArrayList<>();
		s.add("rohith");
		s.add("keerthi");
		s.add("hari");
		System.out.println
		("students"+s);
		System.out.println(s.get(0));
		s.set(1,"kiran");
		System.out.println("students"+s);
		s.remove("keerthi");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		
	}
}