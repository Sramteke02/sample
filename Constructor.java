
public class Constructor {
	
	
	Constructor(){
		
		System.out.println("Default constructor");
	}

	public static void main(String[] args) {

		Constructor c = new Constructor();// object creation
		Constructor c1 = new Constructor("sanketa",18);
		System.out.println(c1.name);
		System.out.println(c1.age);
		c1.info();
		
	}
	
	int age;
	String name;
	
	// parameterized constructor
	Constructor(String name, int age ){

		this.name = name;
		this.age = age;
		System.out.println("Parameterized constructor");
	
}
	public void info() {
		System.out.println("just the info");
	}

}