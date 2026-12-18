package svpcet;

class student{
	private String name;
	private int age;
	student(String name,int age){
		this.name=name;
		this.age=age;
	}
	String getName(){
		return name;
		
	}
	int getAge() {
		return age;
	}
	public class privateclass{
		public static void main(String []args) {
			student s=new student("rakshitha",19);
			String f=s.getName();
			int a=s.getAge();
			System.out.println(f);
			System.out.println(a);
		}
	}

}
