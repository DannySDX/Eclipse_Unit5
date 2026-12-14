package pack_tests;



import pack_2D.Circle;
import pack_2D.Rectangle;
import pack_3D.Cylinder;
import pack_3D.Sphere;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c1 = new Circle(8);
		Rectangle r1 = new Rectangle(10,15);
		Cylinder cy1 = new Cylinder(20, 15);
		Sphere sp1 = new Sphere(12);
		
		System.out.println("Area Circle ="+c1.area());
		System.out.println("Area Rectangle ="+r1.area());
		System.out.println("Area Cylinder ="+cy1.volume());
		System.out.println("Area Sphere ="+sp1.volume());
	}

}
