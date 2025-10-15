
public class StringCode2 {

	public static void main(String[] args) {
		// occurrence of character a in name
		String name =  "sanketa ramteke";
		int number = 0;
		int size = name.length();
		
		
	 for (int i =0; i<=size-1; i++) {
		 
		 char letter = name.charAt(i);
		 if(letter== 'a') {
			 
			 number++;
		 }
	 }
	System.out.println(number);		
		
		
	}

}
