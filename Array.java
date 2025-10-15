
public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1,2,3,4,5,6,7,8,9,10};// integer type array// this is array initialization
		

		int b[][] = { {1,2,3,4},
		              {1,5,6,6},
		              {3,5,9,9}
		};
		
		int r = b.length;
		int c = b[0].length;
		System.out.println("the value of row " +r);
		System.out.println("the value of column " +c);
		
		for(int i=0; i<r; i++) {
			
			for (int j=0; j < c; j++) {
				
				System.out.print(b[i][j]);
			}
			System.out.println();
			
		}
		
			
	}

}
