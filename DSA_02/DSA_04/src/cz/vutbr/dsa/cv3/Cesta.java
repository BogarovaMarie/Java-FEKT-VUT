package cz.vutbr.dsa.cv3;

public class Cesta {
	private Graf g;
	private String posledniUzel;
	private int cena=0;

	public Cesta(Graf g, String nazevUzlu) {
		this.setPosledniUzel(nazevUzlu);
		this.g=g;
	}

	public void pridejVrchol(String nazevUzlu) {
		Uzel v1 = this.g.getVrchol(nazevUzlu);
		Uzel v2 = this.g.getVrchol(nazevUzlu);
		this.cena += v1.getPrimaCena(v2);
	}

	public int getCena() {
		return cena;
	}

	public String getPosledniUzel() {
		return posledniUzel;
	}

	public void setPosledniUzel(String posledniUzel) {
		this.posledniUzel = posledniUzel;
	}
	/*
	private boolean jeReseni() {
		//uz mam cestu od prvniho po posledni!
		return this.equals(posledniUzel);
	} */

}
