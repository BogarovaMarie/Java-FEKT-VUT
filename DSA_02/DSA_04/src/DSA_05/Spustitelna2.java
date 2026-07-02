package DSA_05;

public class Spustitelna2 {
	public static void main(String[] args) {
	MujStrom s = new MujStrom();
	s.vloz(7);
	s.vloz(5);
	s.vloz(14);
	s.vloz(1);
	s.vloz(6);
	s.vloz(16);
	s.vloz(10);
	
    //boolean jePrazdny = s.jePrazdny();
	s.vypisInOrder();
	s.vypisPostOrder();
	s.vypisPreOrder();
	
	s.vypisListyStromu();
	System.out.println(s.contains(5));
	System.out.println(s.contains(0));
	s.vytiskniVReverznimPoradi();
	
	}
}
