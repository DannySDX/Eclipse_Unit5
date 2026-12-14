package empresa;

public class Person {
	private String name;
	private	String dni;
	private	int height;
	private	int weight;
 	
public Person(String name,String dni, int height,int weight){
 		this.name = name;
 		this.dni = dni;
 		this.height = height;
 		this.weight = weight;
 		
 	}
 	
 	public Person(String dni) {
 		this.name = "John doe";
 		this.dni = dni;
 		this.weight =0;
 		this.height = 0;
 	}
 	@Override
 	public String toString() {
 		// TODO Auto-generated method stub
 		return "Name: "+name+" | Weight: "+weight;
 	}
}
