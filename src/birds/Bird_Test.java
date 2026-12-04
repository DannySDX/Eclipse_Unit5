package birds;

public class Bird_Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tweety t1 = new Tweety('M', 15, 20, 10);
		Parrot p1 = new Parrot('F', 13, 'N', "Sky Blue");
		t1.whoAmI();
		p1.whoAmI();
		t1.height();
		p1.whereAreYouFrom();
		t1.setSize(33);
		t1.height();
		p1.setRegion('S');
		p1.whereAreYouFrom();
		System.out.println(Bird.getExist_birds());
	}

}
