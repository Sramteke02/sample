
public class NestedIfElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
		
		NestedIfElse Newnested = new NestedIfElse();
		
		Newnested.divby6(18);
	}
	
	public static void divby6(int n) {
		
		if(n%2==0) {
			System.out.println("The number is even");
		
			if(n%6==0){
				
				System.out.println("and the number is divisible by 6");
			}
			
			else {
				System.out.println("The number is not divisible by 6");
				
			}
		}

		else {
			System.out.println("The number is odd");
			
		}
	
		}
		
		
	}
	
	

