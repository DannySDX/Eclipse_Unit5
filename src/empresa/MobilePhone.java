package empresa;

public class MobilePhone {
	private String number;
	private int battery;
	
	public MobilePhone(String number, int battery){
		this.number = number;
		this.battery = battery;
		
	}
	public void use() {
	if(battery-1>0)
		battery--;
	}
	public String getNumber() {
		return number;
	}
	public int getBattery() {
		return battery;
	}
}
