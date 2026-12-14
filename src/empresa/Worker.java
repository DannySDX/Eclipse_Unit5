package empresa;

public class Worker extends Person {
	private double money;
	private MobilePhone phone;
	public Worker(String name,String dni, int height,int weight,double money,MobilePhone phone){
		super(name, dni, height, weight);
		this.money = money;
		this.phone =phone;
	}
	public Worker(String dni) {
		super(dni);
	}
	
	public void earnMoney(double profit) {
		money+=Math.abs(profit);
	}
	public void spendMoney(double spent) {
		if(!(money-spent<0))
		money-=Math.abs(spent);
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString()+" | Balance: "+money+" | Phone: "+phone.getNumber()+" Battery: "+phone.getBattery()+" |";
	}
	public void work() {
		if(phone.getBattery()-1>=0) {
			phone.use();
			this.earnMoney(10);
		}
		
	}
	
}
