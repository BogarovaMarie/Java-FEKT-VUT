package cz.vutbr.dsa.cv3;

public class Spustitelna {

	public static void main(String[] args) {
		// pridat hrany
		Graf g = new Graf();
		g.pridej(1, 2, 4);
		g.pridej(1, 7, 16);
		// pridat vrcholy
		Cesta c = new Cesta(g, 1);
		c.pridejVrchol(2);
		System.out.println(c.getCena());
	}

}
