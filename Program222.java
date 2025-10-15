import java.util.Arrays;

public class Program222 {

	
	
	public static boolean Anagram(String input1, String input2) {
		
		 // Convert both to lowercase
		input1 = input1.toLowerCase();
		input2 = input2.toLowerCase();
		
		
		   // Convert to character array
		char[] ch1 = input1.toCharArray();
		char[] ch2 = input2.toCharArray();
		
	    // Sort both arrays
       Arrays.sort(ch1);
       Arrays.sort(ch2);
		
       // Compare both arrays
       return Arrays.equals(ch1, ch2);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     String input1 = "Army";
     String input2 = "Mary";
     
     if (Anagram(input1, input2)){
    	 System.out.println(input1 + " and " + input2 + " are anagrams.");
     } else {
         System.out.println(input1 + " and " + input2 + " are NOT anagrams.");
     
     }
	}

}
