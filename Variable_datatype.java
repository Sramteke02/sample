
public class Variable_datatype {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		int a ; // variable declaration
		 a = 5; // variable initialization
		 a = 4; // here changed the variable value, re-initiatization
		int b = 10; // variable definition
	
		System.out.println( "The output of re-initialization variable a is "+a);
		
		int A = 1;
		int B = 10;
		boolean C = B>A;
		System.out.println("The boolean data type output for B>A is "+C);
		
		String D = "Non primitive data type string is explained- written in double quotes ";
		System.out.println(D);
		
		learnString();
	}
	
	public static void learnString() {
		
		String D = "Number of letters method of class string learn";
		int lengthOfString = D.length();
		System.out.println("The lenght of string D is calculated by using lenght() and the output is "+lengthOfString);
	}

}
