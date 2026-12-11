package birds;

public class Bird {
	private char sex;
	private int age;
	private static int exist_birds;
	PersonalData names;
	
	Bird(char sex, int age,PersonalData names){
		this.sex = sex; 	
		this.age = age;
		exist_birds++;
		this.names = names;
	
	}
	public static int getExist_birds() {
		return exist_birds;
	}
	
	public void whoAmI() {
		System.out.println(sex+" | "+ age);
	}
	public void sing() {
		System.out.println("My name is "+names.getBirdName()+", Tweet-tweet");
	}
}
