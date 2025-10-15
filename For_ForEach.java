
public class For_ForEach {

   public static void main(String[] args) {
		
   int a[]= {1,2,3,4,5,6,7,8,9,10};
  // System.out.println(a[9]);
   String s[]= {"bhavesh","sanketa","Prachi"};
   for( String P:s){
	   System.out.println(P);
   };
   for(int i=0; i<11; i++ ) {
	   
	   System.out.println(i);
	  ForArray();
	  // ArrayForeach();
   }
    
	}
   
   public static void ForArray() {
	   
	   int b[] = {11, 36, 56, 30};
	   
	   System.out.println(b.length);
	   
	   for(int i=1; i<b.length; i++) {
		   
		   System.out.println(b[i]); 
		   OuterInnerLoop();
	   }
	 
   }
   
   public static void OuterInnerLoop() {
	   
	   for(int m=1; m<2; m++) {
		   System.out.println("Outer loop " +m);
		   
		    for(int n=1; n<3; n++) {
		    	System.out.println(" Inner loop " +n);
		    }
		   
	   }
   } 
   
   public static void ArrayForeach() {
	   
	   int p[][] = {
			   
			   { 1, 2, 3},
			   { 8, 5, 9},
			   { 4, 7, 3}
		
        };
	    for(int row[]: p) {
	    	for (int e: row) {
	    		
	    		System.out.println(row);
	    		
	    		
	    	};
	    	// this is wrong but make it right
	    	
	    };
	    
	    
	    
	    
	   
	   
   };
   

}
