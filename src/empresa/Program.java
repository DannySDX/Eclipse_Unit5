package empresa;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MobilePhone phone1 = new MobilePhone("612567972", 90);
		Worker w1 = new Worker("Juan Andres", "82465321F", 175, 70, 232, phone1);
		System.out.println(w1);
		w1.work();
		w1.work();
		System.out.println(w1);
	}

}
