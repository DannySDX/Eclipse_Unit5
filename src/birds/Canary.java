package birds;

public class Canary extends Bird {
	private double size;
	
	Canary(char sex, int age, double size,PersonalData names){
		super(sex, age,names);
		this.size = size;
	}
	Canary(char sex, int age,PersonalData names){
		super(sex, age, names);
		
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
