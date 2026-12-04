package birds;

public class Tweety extends Canary{
	private int movies;
	
	Tweety(char sex, int age, double size,int movies){
		super(sex, age,size);
		this.movies = movies;
	}
	public static void main(String[] args) {
		Tweety t1 = new Tweety('M', 15, 20, 10);
		Parrot p1 = new Parrot('F', 13, 'N', "Sky Blue");
		t1.whoAmI();
		p1.whoAmI();
		t1.height();
		p1.whereAreYouFrom();
		t1.setSize(25);
		t1.height();
		p1.setRegion('S');
		System.out.println(Bird.getExist_birds());
		
	}
}
