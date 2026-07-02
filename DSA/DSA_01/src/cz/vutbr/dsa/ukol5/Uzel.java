package cz.vutbr.dsa.ukol5;

import java.util.Vector;

public class Uzel {
	private Uzel uzel;
	private String nazev;
	private Vector<Uzel> soused = new Vector<>();
	

	public Uzel getUzel() {
		return uzel;
	}

	public void setUzel(Uzel uzel) {
		this.uzel = uzel;
	}
	
	public void printUzel(Uzel uzel) {
		System.out.println("Toto je Uzel" + uzel);
	}
	
	public void pridejSouseda(Uzel novySoused) {
		soused.add(novySoused);
	}
	
	public Uzel(String nazev) {
		super();
		this.nazev = nazev;
	}

	public void vypisSousedy() {
		for (Uzel uzel : soused) {
			System.out.println(uzel.nazev);
		}
	} 
}
