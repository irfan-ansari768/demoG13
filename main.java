package workshop6;

public class main {
	public static void main(String[]args) {
		main m = new main();
		m.studentsInfo();
		
	}
	public void studentsInfo() {
		student s = new student();
		
		System.out.println("the name is"+s.name);
		System.out.println("the age is"+s.age);
		System.out.println("the module is"+s.module);
	}

}
