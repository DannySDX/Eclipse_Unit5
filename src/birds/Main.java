package birds;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PersonalData per1 = new PersonalData("Tweety1", "Owner1");
		PersonalData per2 = new PersonalData("Tweety1", "Owner2");
		PersonalData per3 = new PersonalData("Tweety1", "Owner3");
		Tweety tweet1 = new Tweety('M', 20, 15, 20, per1);
		Tweety tweet2 = new Tweety('F', 15, 20, 15, per2);
		Tweety tweet3 = new Tweety('M', 20, 15, 20, per3);
		tweet1.names.setBirdName("NewTweet");
		tweet2.names.setOwner("NewOwner");
		PersonalData per4 = new PersonalData("Parrot", "Parrot OWner");
		Parrot par1 = new Parrot('F', 20, 'N', "Candy Red", per4);
		par1.sing();
		tweet1.sing();
		tweet2.sing();
		tweet3.sing();
		System.out.println("Bird Name: "+tweet1.names.getBirdName()+" | Owner Name: "+tweet1.names.getOwner());
	}

}
