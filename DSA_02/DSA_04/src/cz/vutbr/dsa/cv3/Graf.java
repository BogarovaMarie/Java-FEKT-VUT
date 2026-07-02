package cz.vutbr.dsa.cv3;

import java.util.HashMap;

public class Graf {
	private HashMap<String, Uzel> uzly = new HashMap<String, Uzel>();
	
	public void pridej(String nazevUzlu1, String nazevUzlu2, int vaha) {
		// TODO Auto-generated method stub
		Uzel u1 = vezmiExistujiciNeboVytvor(nazevUzlu1);
		Uzel u2 = vezmiExistujiciNeboVytvor(nazevUzlu2);
		
		u1.pridejSouseda(u2, vaha);
		u2.pridejSouseda(u1, vaha);
	}

	private Uzel vezmiExistujiciNeboVytvor(String nazevUzlu) {
		Uzel u = uzly.get(nazevUzlu);
		
		if(u == null) {
			u = new Uzel();
		}
		return u;
	}

	public Uzel getVrchol(String nazevUzlu) {
		return uzly.get(nazevUzlu);
	}

}
