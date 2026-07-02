package cz.vutbr.dsa.ukol3;

public class Spustitelna {
	public static void main(String[] args) {
		Paket p1 = new Paket(1);
		Paket p2 = new Paket(2);
		Paket p3 = new Paket(3);
		Paket p4 = new Paket(4);
		
		p1.setDalsi(p2);
		p2.setDalsi(p3);
		p3.setDalsi(p4);
		
		p1.getDalsi();
		p2.getDalsi();
		p3.getDalsi();
		p4.getDalsi();
	}
	
}
