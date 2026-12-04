package birds;

public class Bird {
	private char sex;
	private int age;
	private static int exist_birds;
	
	Bird(char sex, int age){
		this.sex = sex; 	
		this.age = age;
		exist_birds++;
	
	}
	public static int getExist_birds() {
		return exist_birds;
	}
	
	void whoAmI() {
		System.out.println(sex+" | "+ age);
	}
}
