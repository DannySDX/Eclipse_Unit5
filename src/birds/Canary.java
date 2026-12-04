package birds;

public class Canary extends Bird {
	private double size;
	
	Canary(char sex, int age, double size){
		super(sex, age);
		this.size = size;
	}
	Canary(char sex, int age){
		super(sex, age);
		
	}
	void height() {
		if(size>30)
			System.out.println("Tall");
		if(size <= 30 && size >=15)
			System.out.println("Medium");
		if(size<15)
			System.out.println("Small");
	}
	public void setSize(double size) {
		this.size = size;
	}
}
