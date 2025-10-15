
public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String name = "sanketa";
		int size = name.length();
		
		
		
		for (int i= size-1; i>=0; i--) {
			
			System.out.print(name.charAt(i));
			
		}
		System.out.println();
		// second way 
		
		String surname = "ramteke";
		int len = surname.length();
		String revsur = "";
		
		for (int j = len-1; j>=0; j--) {
			revsur = revsur + surname.charAt(j);
		}
		System.out.println(revsur);
		
		
		// 3rd way
		
		String full = "hello";
		StringBuffer sb = new StringBuffer(full);
	
		System.out.println(sb.reverse());
		
		// in parts
		
		String all = "sanketa ramteke";
		
		String[] parts =  all.split(" ");
		
		StringBuffer hi = new StringBuffer(parts[0]);
		//4th way 
		String name1 = "sanketa ramteke";
        String result ="";
        int size1 = name1.length();
        
        for(int i=size-1; i>=7; i--){
             
            result = result + name1.charAt(i);
        }
        //remain one as it is
         for(int i=0; i<=size1-8; i++){
             
            result = result + name1.charAt(i);
        }
        
        System.out.println(result);
		
		
	}

}