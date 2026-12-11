package furniture;

public class Product {
	private double price;
	private String wood;
	
	public Product(double price, String wood) {
		this.price = price;
		this.wood = wood;
		
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Wood type: "+wood+" | Price: "+price+"$ |";
	}
}
