package birds;

public class Tweety extends Canary{
	private int movies;
	
	Tweety(char sex, int age, double size,int movies,PersonalData names){
		super(sex, age,size,names);
		this.movies = movies;
	}
	
	public void sing() {
		System.out.println("My name is "+names.getBirdName()+", Tweet-tweet I am a Tweety");
	}
	public static void main(String[] args) {
		PersonalData p1 = new PersonalData("Tweety", "Sam");
		PersonalData p2 = new PersonalData("Parrot", "Max");
		Tweety t1 = new Tweety('M', 15, 20, 10,p1);
		Parrot parrot1 = new Parrot('F',15, 'N', "Sky Blue", p2);
		t1.whoAmI();
		parrot1.whoAmI();
		t1.height();
		parrot1.whereAreYouFrom();
		t1.setSize(25);
		t1.height();
		parrot1.setRegion('S');
		System.out.println(Bird.getExist_birds());
		
	}
}
