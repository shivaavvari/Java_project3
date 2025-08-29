import java.util.Scanner;

import javax.sound.midi.VoiceStatus;

public class Do_while_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       System.out.println("Welcome to calculator menu driven operation");
       int op1 =0;
       int op2 =0;
       int choice;
       
       do {
		   System.out.println("Press 1 for addition");
		   System.out.println("Press 2 for division");
		   System.out.println("Press 3 for multiplication");
		   System.out.println("Press 4 for substraction");
		   System.out.println("Press 5 for modulo");
		   System.out.println("Press 6 for exit");
		   Scanner sc = new Scanner(System.in);
		   choice = sc.nextInt();
               
		   switch (choice) {
		case 1:
			
			   op1 = getData("operand1");
			   op2=  getData("operand2");
		       System.out.println("The value of addition is:"+(op1+op2));
			   break;
		case 2:
			   op1 = getData("operand1");
			   op2= getData("operand2");
		       System.out.println("The value of division is:"+(op1/op2));
			  
			break;
		case 3:
			   op1 = getData("operand1");
			   op2= getData("operand2");
		        System.out.println("The value of multiplication is:"+(op1*op2));
			  
			break;
		case 4:
			op1 = getData("operand1");
			op2= getData("operand2");
		          
			System.out.println("The value of substract is:"+(op1-op2));
			  
			break;
		case 5:
			op1 = getData("operand1");
			op2= getData("operand2");
		       
			System.out.println("The value of modulo is:"+(op1%op2));
			  
			break;
		case 6:
			  
			break;

		default:
			System.out.println("Please enter the selection");
		}

	} while (choice!=6);
    
	}
	
	public static int getData(String s) {
		
		System.out.println("Please enter the data for "+ s);
		Scanner sc = new Scanner(System.in);
		return sc.nextInt();
	
	}

}

