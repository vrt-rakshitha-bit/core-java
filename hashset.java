package svpcet;
import java.util.*;
public class hashset{
	public static void main(String args[]) {
		Set<String> name=new HashSet<>();
		name.add("rohith");
		name.add("keerthi");
		name.add("hari");
		System.out.println
		(name);
		System.out.println(name.contains("rohith"));
	
		name.remove("keerthi");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
		
	}
}