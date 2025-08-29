import java.util.Scanner;

public class Decision_Making_Demo {

	public static void main(String[] args) {
		//Decision Making Statements
		//if statment
		//name,age. If age >=18 
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name");
		String name = sc.next();
		System.out.println("Enter the Age");
		int age = sc.nextInt();
		
		if( age>18)
		{
			System.out.println("Welcome  " + name +" You are eligible for Voting");
		}
		
       		
		
		
		}
	}
	

