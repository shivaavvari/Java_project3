import java.util.Scanner;

public class IF_Else_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

				// if-else statement
			//username, Password
			// Login failed username and password
		    Scanner sc = new Scanner(System.in);
		    System.out.println("Enter the username");
		    String name = sc.next();
		    System.out.println("Enter the Password");
		    String Password = sc.next();
		    
		    if (name.equals("shiva") && Password.equals("123")) {
		    	System.out.println("            Welcome" + name);
				
			}
		    else {
				
		    	System.out.println("Login Failed ");
			}
		}
		
	}


