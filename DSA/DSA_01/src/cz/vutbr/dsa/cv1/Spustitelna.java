package cz.vutbr.dsa.cv1;

public class Spustitelna {
	public static void main(String[] args) {
		Auto t1 = new Auto();
		t1.cena = 100;
		t1.nazev = "Škoda";
		
		Auto t2 = new Auto();
		t2.cena=500;
		t2.nazev="Audi";

		Auto t3=t1;
		
		Auto t4 = new Auto();
		t4.cena=300;
		t4.nazev="BMW";
		
		System.out.println(t3);
		
	}
}
