package birds;

public class PersonalData {
	private String birdName,owner;
	
	public PersonalData(String b,String o) {
		this.birdName = b;
		this.owner = o;
	}
	public String getBirdName() {
		return birdName;
	}
	public String getOwner() {
		return owner;
	}
	public void setBirdName(String birdName) {
		this.birdName = birdName;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
}
