import java.util.Scanner;


public class Check_Age {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the Age");
		int age = Integer.parseInt(sc.next());
		
		if (age>18)
		{
			System.out.println("Welcome! You are eligible to vote");
		}
		else {
			System.out.println("Thank you!");
		}
	}

}


