package empresa;

public class Company {
	private String name;
	private double profit;
	private Worker owner,manager;
	
	public Company(String name,double profit,Worker owner){
		this.name = name;
		this.profit = profit;
		this.owner = owner;
	}
	
	public void hireManager(Worker manager) {
		this.manager = manager;
	}
	public void work() {
		if(manager!=null)
			manager.work();
	
		owner.work();
		profit+= manager==null? 50:100;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		if(manager!=null)
			return "| Company Name: "+name+" | Profits: "+profit+" | Owner: "+owner.toString()+" Manager: "+ manager.toString();
		return "| Company Name: "+name+" | Profits: "+profit+" | Owner: "+owner.toString();
	}
}
