package svpcet;

import java.util.*;
public class hashmap{
	public static void main(String args[]) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101 ,"rohith");
		s.put(102,"keerthi");
		s.put(103,"hari");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("keerthi"));
		System.out.println(s.size());
		s.remove("keerthi");
		System.out.println(s);
		
	}
}
