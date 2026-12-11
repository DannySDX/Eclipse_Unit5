package birds;

public class Parrot extends Bird {
	private char region;
	 private String color;
	
	public Parrot(char sex, int age,char region,String color,PersonalData names){
		super(sex, age,names);
		this.region = region;
		this.color =color;
		
	}
	public void whereAreYouFrom() {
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
	public void sing() {
		System.out.println("My name is "+names.getBirdName()+", Tweet-tweet pretty parrot");
	}
}
