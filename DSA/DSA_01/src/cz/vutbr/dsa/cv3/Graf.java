package cz.vutbr.dsa.cv3;

import java.util.HashMap;

public class Graf {
	private HashMap<Integer, Vrchol> vrcholy = new HashMap<Integer, Vrchol>();
	public void pridej(int idUzlu1, int idUzlu2, int vaha) {
		// TODO Auto-generated method stub
		Vrchol u1 = vezmiExistujiciNeboVytvor(idUzlu1);
		Vrchol u2 = vezmiExistujiciNeboVytvor(idUzlu2);
		
		u1.pridejSouseda(u2, vaha);
		u2.pridejSouseda(u1, vaha);
	}

	private Vrchol vezmiExistujiciNeboVytvor(int idUzlu) {
		Vrchol u = vrcholy.get(idUzlu);
		
		if(u==null) {
		u = new Vrchol();
		}
		return u;
	}

	public Vrchol getVrchol(int idUzlu) {
		return vrcholy.get(idUzlu);
	}

}
