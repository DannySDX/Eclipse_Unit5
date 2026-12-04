package birds;

public class Parrot extends Bird {
	private char region;
	 private String color;
	
	public Parrot(char sex, int age,char region,String color){
		super(sex, age);
		this.region = region;
		this.color =color;
		
	}
	void whereAreYouFrom() {
		if(region == 'N')
			System.out.println("North");
		if(region == 'E')
			System.out.println("East");
		if(region == 'S')
			System.out.println("South");
		if(region == 'W')
			System.out.println("West");
	}
	public void setRegion(char region) {
		this.region = region;
	}
}
