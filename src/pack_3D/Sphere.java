package pack_3D;

public class Sphere {
	private double radius;
	
	public Sphere(double radius) {
		this.radius = radius;
		
	}
	
	public double volume() {
		Cylinder c1 = new Cylinder(radius*2, radius);
		return c1.volume()*(2.0/3);
	}
}
