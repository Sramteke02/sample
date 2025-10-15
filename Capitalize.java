
public class Capitalize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       String name ="sanketa ramteke";
       String result = capitalizeFirstAndLast(name);
       System.out.println(result); 
	}

	public static String capitalizeFirstAndLast(String name) {
		String[] words = name.split(" ");
		StringBuilder SB = new StringBuilder();
		
		
		for (int i=0; i< words.length; i++ ) {
			String single = words[i];
			int size = single.length();
			if(size==1) {
				SB.append(Character.toUpperCase(single.charAt(0)));
			}
			else if (size == 2) {
	            // Two character word, capitalize both characters
	            SB.append(Character.toUpperCase(single.charAt(0)));
	            SB.append(Character.toUpperCase(single.charAt(1)));
	        } 
			else {
				char first = Character.toUpperCase(single.charAt(0));
				String middle = single.substring(1, size-1);
				char last = Character.toUpperCase(single.charAt(size-1));
				SB.append(first).append(middle).append(last);
			}
			
			if (i != words.length-1) {
				SB.append(" ");
			}
		}
		return SB.toString();
		
		
		
		
	}
}
