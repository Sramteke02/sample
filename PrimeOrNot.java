
public class PrimeOrNot {

	public static void main(String[] args) {
		
		
		int n = 9;
		int m = n;
		boolean prime = true;
		
		//if (n==2) {System.out.println(n +" Is a prime number");}
		
		if (n == 1 || n == 0) {
			
			System.out.println(n +" Not a prime number");
		}
		else 
			{	
			for (int i =2; i <= Math.sqrt(m); i++) {
				
				if(n%i== 0) {
					prime = false;
					break;
				}
				
		  }
		}
		
		if (prime == true) {
			System.out.println(n +" is a prime number");
		}
		else {
			
			System.out.println(n +" Not a prime number");
		} 
			
			
		System.out.println();
		
		//NoOfPrime();
	}
	
	// how many prime numbers from number 1 to 10
	 public static void NoOfPrime() {
		 
		 for (int a=1; a< 11; a++) {
				
				if (a==2) {System.out.println(a +" Is a prime number");}
				
				if (a == 1 || a == 0) {
					
					System.out.println(a +" Not a prime number");
				}
				else 
					{	
					for (int i =2; i<a; i++) {
						
						if(a%i== 0) {
							System.out.println(a +" Not a prime number");
							break;
						}
						else {
							System.out.println( a+" is a prime number");
							break;
						}
						
					   }
					}
			 
			 
			 
		 }
		 
		 
		 
		 
	 }
	 

}
