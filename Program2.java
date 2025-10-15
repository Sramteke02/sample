
public class Program2 {
		

	public static void main(String[] args) {

		String name = "sanketa ramteke";
		//String v[] = //{"a, e, i , o, u"};
		int no = 0;
		String vowels ="";
		int size = name.length();
		
		for(int i =0; i < size; i++) {
			
			char letter = name.charAt(i);
			if(letter== 'a' || letter == 'e' || letter == 'i' || letter == 'o'|| letter == 'u') {
				vowels = vowels + letter;
				no++;
			}
			
			
		};
		
		System.out.println("Vowels: "+vowels);
		System.out.println("No of vowels "+no);
		
		
	}

}
