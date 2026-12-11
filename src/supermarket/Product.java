package supermarket;

public class Product {
	private boolean offer;
	private String type;
	private double price;
	
	public Product(boolean offer, String type, double price) {
		
		this.offer = offer;
		this.type = type;
		this.price = price;
	}
	
	 public boolean isExpensive() {
		return price>200;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String str= offer==true? "Offer!":"regular price";
		return "Product: "+type+" | Price: "+price+" | "+str;
	}
}
