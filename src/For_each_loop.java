import java.util.Scanner;

public class For_each_loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the length of Array");
		int n = sc.nextInt();
		int[] arra = new int[n];
		
		for (int i =0; i<n;i++)
		{
			System.out.println("Please enter"+ i+ "number  in array");
			
			arra[i] = sc.nextInt();  		
		}
		
		
		for (int i : arra) {
			System.out.println("The numbers in array "+i+"\n");
			
		}
		
		System.out.println("Thank you");
	}

}
