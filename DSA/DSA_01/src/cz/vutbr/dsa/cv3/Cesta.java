package cz.vutbr.dsa.cv3;

public class Cesta {
	private Graf g;
	private int posledniUzel;
	private int cena=0;

	public Cesta(Graf g, int idUzlu) {
		this.setPosledniUzel(idUzlu);
		this.g=g;
	}

	public void pridejVrchol(int idUzlu) {
		Vrchol v1 = this.g.getVrchol(idUzlu);
		Vrchol v2 = this.g.getVrchol(idUzlu);
		this.cena += v1.getVzdalenost(v2);
	}

	public int getCena() {
		// TODO Auto-generated method stub
		return cena;
	}

	public int getPosledniUzel() {
		return posledniUzel;
	}

	public void setPosledniUzel(int posledniUzel) {
		this.posledniUzel = posledniUzel;
	}

}
