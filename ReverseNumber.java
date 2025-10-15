
public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num = 12378945;
int result =0;

while(num !=0) {
	
	int rem = num%10;
	result = result * 10 + rem;//5, 50+4, 54 -----
	
	num =num/10;
}
System.out.println("result   " +result);
	}

}
