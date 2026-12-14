package empresa;

public class Program2 {

	public static void main(String[] args) {
		MobilePhone phone1 = new MobilePhone("612567972", 90);
		Worker manager = new Worker("Juan Andres", "82465321F", 175, 70, 232, phone1);
		
		MobilePhone phone2 = new MobilePhone("672942032", 90);
		Worker owner = new Worker("John Elden Ring", "82465321F", 182, 80, 23200, phone2);
		
		Company c1 = new Company("FromSoftware", 90000, owner);
		
		System.out.println(c1);
		c1.hireManager(manager);
		System.out.println(c1);
		c1.work();
		c1.work();
		System.out.println(c1);
		
		MobilePhone phone3 = new MobilePhone("65672912", 90);
		Worker manager2 = new Worker("Lelouch Britannia", "8658321E", 172, 65, 2892, phone3);
		
		MobilePhone phone4 = new MobilePhone("75934594", 90);
		Worker owner2 = new Worker("Griffith", "66321890I", 180, 70, 290000, phone4);
		
		Company c2 = new Company("Britannia Daycare", 130230, owner2);
		
		
		System.out.println(c2);
		c2.work();
		System.out.println(c2);
		c2.hireManager(manager2);
		c2.work();
		System.out.println(c2);
		c2.work();
		
		System.out.println();
		System.out.println(c2);
		System.out.println(owner);
		System.out.println(manager2);
		
	}

}
