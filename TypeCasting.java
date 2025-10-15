
public class TypeCasting {

	public static void main(String[] args) {

		double b = 5.9;
		int a = (int)b;
		
		System.out.println("double " +b);
		System.out.println("Narrowing, converted double to int " +a);
		
		
		int i= 8;
		double j = i; // automatic casting integer to double
		System.out.println("Automatic converted int to double widenning float " +j);
	

		float c = 8;
		int d=(int)c;
	    System.out.println("Converted float to integer " +d);
	    
	    
	    //String to integer conversion
	    String m = "20";
	    int n = Integer.parseInt(m);
	    System.out.println("Converted string to integer " +n);
	    
	    //Integer to string
	    int g = 35;
	    String f = String.valueOf("Converted int to string " +g);
	    
	}

}
