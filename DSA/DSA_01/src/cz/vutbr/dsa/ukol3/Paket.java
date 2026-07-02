package cz.vutbr.dsa.ukol3;

public class Paket {
	private int data;
	private Paket dalsi;
	
	public Paket(int data) {
		super();
		this.data = data;
	}
	public int getData() {
		return data;
	}
	public void setData(int data) {
		this.data = data;
	}
	public Paket getDalsi() {
		return dalsi;
	}
	//CTRL alt h
	public void setDalsi(Paket dalsi) {
		this.dalsi = dalsi;
	}
	
	
}
