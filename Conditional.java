
public class Conditional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		System.out.println("Sanketa");
		
		ifelse(1,2);
        ifelseelse(2,1);
		
		System.out.println();
	}

	public static void ifelse(int a, int b) {
		
		if (a==b) {
			System.out.println("a and b value is equal");
		}
		else {
			System.out.println("a and b value is not equal");
		}
	}
	
	
	public static void ifelseelse(int c, int d) {
		if (c>d) {
			System.out.println("c is greater than d");
		}
		else if (c<d){
			System.out.println("c is less than d");
			}
		else {
			System.out.println("c and d is equal");
		}
		
		
		
		
	}
	
	
}
