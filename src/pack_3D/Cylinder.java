package pack_3D;

import pack_2D.Circle;

public class Cylinder {
	private double height,radius;
	
	public Cylinder(double height, double radius) {
		this.height = height;
		this.radius = radius;
	}
	public double volume() {
		Circle c1 = new Circle(radius);
		return (Math.round((c1.area()*height)*100))/100.0;
	}
}
