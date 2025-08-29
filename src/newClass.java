import org.omg.CORBA.StructMember;

public class newClass {
  public static void main(String[] args) {
    
	   int a1 = 10, b1 = 2;
      //0000 1010
	  //0000 0010
     	 
	  System.out.println("This is new");
   	  System.out.println(3>5);
      System.out.println(~a1);
      System.out.println(~b1);
      System.out.println("********Realational Operators*****************");
      System.out.println(60<<2);//240
      System.out.println(60>>2);
      System.out.println(1&1);//1
      System.out.println(1^1);//1
      System.out.println(1|1);
    
      //unary operator(++,--,!)
      
      int x= 10;
      System.out.println(x++);
      System.out.println(++x);
      System.out.println(x--);
      System.out.println(--x);
     
      boolean b2 =false;
      System.out.println(!b2);
      
      //Logical operators
      boolean exp1 = (10>5);
      boolean exp2 = (20<40);
      
      System.out.println(exp1 && exp2);
      System.out.println(exp1 && !exp2);
      System.out.println(exp1 || !exp2);
      boolean var=(10>5) ? exp1:exp2;
      System.out.println(var);
      
      // java stringof operator
      String str= new String("Shiva Avvari");
      
      System.out.println(str instanceof String);//true
      
  }
}


