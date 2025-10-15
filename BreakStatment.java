
public class BreakStatment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for (int i=0; i < 3; i++) {
			
			if (i==2) {
				
				break;
			}
			System.out.println(i);
		}
		System.out.println();
		
		breakwhile();
		
		System.out.println();
		breakdowhile();
		
	  }

	
	
	
	public static void breakwhile() {
	int a = 1;
	while(a<=5) {
		
		
		if(a==3) {
			break;
		}
		
		System.out.println(a);
		a++;
		}
		
		
}



public static void breakdowhile() {
	int b= 1;
	do {
		
		if(b==3) {
			break;
		}
		
		System.out.println(b);
		b++;
	}
	while (b<10);	
}






	
}
