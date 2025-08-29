
public class Student {
 
	private String studentname;
	private int rollno;
	private int age;
	private String subject;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	public Student(String a,int b, int c, String d) {
		// TODO Auto-generated constructor stub
	studentname= a;
	rollno=b;
	age=c;
	subject=d;
	
	}
	
    public String getStudentname() {
		return studentname;
	}


	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}


	public int getRollno() {
		return rollno;
	}


	public void setRollno(int rollno) {
		this.rollno = rollno;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}



	
	@Override
	public String toString() {
		return "Student [studentname=" + studentname + ", rollno=" + rollno + ", age=" + age + ", subject=" + subject
				+ "]";
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Student s1 = new Student("ajay",12,22,"chemistry");
        Student s2 = new Student("vinay",13,22,"physics");
        Student s3 = new Student("suhas",14,23,"english");
        Student s4 = new Student("Vijay",15,22,"computers");
        
        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());
        System.out.println(s4.toString());
        
        Student s5= new Student();
        s5.setAge(10);
        s5.setStudentname("Amrit");
        s5.setRollno(10);
        s5.setSubject("science");
        System.out.println(s5.toString());
        
        System.out.println(s5.getAge());
	}

}
