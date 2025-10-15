
public class ProgramArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int elements[] = {1,3,5,5, 7, 9, 4,7, 8};
	     int size = elements.length;
	     
	     for(int i=0; i<= size-1; i++){
	         for (int j= i+1; j<=size-1; j++){
	            
	             if(elements[i] == elements[j]){
	                 System.out.println(elements[i]);
	                break; 
	             }
	             
	         }
	     }
	}

}
