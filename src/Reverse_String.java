import java.util.Scanner;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    System.out.println("Please enter  the string to be Reversed");
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    char[] charArray = s.toCharArray();
    
    for(int i= charArray.length-1; i>=0; i--)
    {
     System.out.print(charArray[i]);
	}

}

}