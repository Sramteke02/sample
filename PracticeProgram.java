import java.util.Scanner;

public class PracticeProgram {

	public static void main(String[] args) {
		PracticeProgram hi = new PracticeProgram();
		//hi.scan();
		//hi.ConvertFtoC();
		hi.Swap();
	}
	
	public static void scan() {
		
	int a;
	String name;
	
	Scanner scc = new Scanner(System.in); // Create Scanner object
	System.out.println("Enter the number: ");
	a = scc.nextInt(); 
	scc.nextLine();
	System.out.println("Enter your name: ");
	name = scc.nextLine(); // Read a full line of text
	System.out.println("Enter your name: "+name);
	};
	
	public static void ConvertFtoC() {
		int f;
		
		Scanner ab = new Scanner(System.in);
		System.out.println("Enter the temp in fah ");
		f = ab.nextInt();
		f = (f-32)* 5/9;
		System.out.println("the temp in cel is "+f);
		
		
	}
	
	public static void Swap() {
		int x, y;
		System.out.println("values of x, value of y ");

		Scanner haha = new Scanner(System.in);
	
		x = haha.nextInt();
		y = haha.nextInt();
		
		System.out.println("values of x "+x+" value of y "+y);
		
		x= x+y;
		y= x-y;
		x= x-y;
		
		
		System.out.println("values of x "+x+" value of y "+y);

	}
	
}




















