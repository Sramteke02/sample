
public class Variable_nonstatic {

	  int c = 1;// global non static variable
      static int d = 8; // static variable
	
	  public static void main(String[] args) {
		// TODO Auto-generated method stub
         int a = 2; // local static variable
         System.out.println("The output of variable a is "+a);
         
         
         other1();
         
         
         Variable_nonstatic other3 = new Variable_nonstatic();
         other3.other2();
         
         System.out.println("The output of non static variable d is "+other3.d);
         
         add(1,2);// 1 and 2 is argument
      
	}
	  
	  public static void other1(){
		  
		  int a = 10;
		  System.out.println("The output of method outside the main method a is "+a);
	  }
	  
	  public void other2() {
		  
		  int a = 25;
		  System.out.println("The output of non-static method outside the main method a is  "+a);
	  }
	  
	  public static void add(int a, int b) {
		  System.out.println(a+b);
	  }
	 
	  

}
