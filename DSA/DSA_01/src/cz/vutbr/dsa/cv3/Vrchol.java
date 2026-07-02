package cz.vutbr.dsa.cv3;

import java.util.LinkedList;

public class Vrchol {
	private LinkedList<Vrchol> sousede = new LinkedList<Vrchol>();
	private LinkedList<Integer> vahy = new LinkedList<Integer>();
	
	public void pridejSouseda(Vrchol soused, int vaha){
		sousede.add(soused);
		vahy.add(vaha);
	}

	public int getVzdalenost(Vrchol v2) {
		// TODO Auto-generated method stub
		return 0;
	}
}
