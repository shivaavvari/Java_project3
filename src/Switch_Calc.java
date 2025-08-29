import java.util.Scanner;


public class Switch_Calc {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("please enter number 1");
	int numb1 = sc.nextInt();
	System.out.println("please enter number 2");
	int numb2 = sc.nextInt();
	System.out.println("please enter operator symbol");
	char op1 = sc.next().charAt(0);
	switch (op1) {
	case '+':
		System.out.println(numb1+numb2);
		break;
	case '-':
		System.out.println(numb1-numb2);
		break;
	case '/':
		System.out.println(numb1/numb2);
		break;
	case '*':
		System.out.println(numb1*numb2);
		break;

	}
	
		
	
}
}