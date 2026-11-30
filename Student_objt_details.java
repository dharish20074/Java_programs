package revision;

public class Driver {
	public static void printdetails(Student st) {
		System.out.println(st.name);
		System.out.println(st.age);
		System.out.println(st.gender);
		System.out.println(st.rollno);
		System.out.println(st.clgname);
	}
	
	
	public static void main(String [] args) {
		Student s1=new Student();
		s1.name="Raghul";
		s1.age=19;
		s1.gender='M';
		s1.rollno=123;
		s1.clgname="paniii";
		
		Student s2=new Student();
		s2.name="ram";
		s2.age=19;
		s2.gender='M';
		s2.rollno=1923;
		
		printdetails(s1);
		
		printdetails(s2);
		
		s1.firstaid();

	}

}
