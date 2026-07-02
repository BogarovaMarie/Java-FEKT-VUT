package cz.vutbr.dsa.ukol2;

import java.util.Vector;

public class Mapa {
	
	private Vector<Auto> auta = new Vector<>();
	
	public void addAuto(Auto auto) {
		this.auta.add(auto);
	}
	
	public Auto getAuto(int index) {
		return auta.elementAt(index);
	}
	public void odstranAuto(int index) {
		auta.remove(index);
	}

	public int getPocetAut() {
		return auta.size();
	}
	
	/*
	public void getAuto(int auto) {
		return Auto;
	}
	
	public void removeAuto(int auto) {
		return Auto;
	}

	public final int getPocetAut(){
	}
	
	
	*/
	
	
	/*
	private Auto a1;
	private Auto a2;
	private Auto a3;
	private Auto a4;
	
	
	
	public void setA4(Auto a4) {
		this.a4 = a4;
	}
	public Auto getA1() {
		return a1;
	}
	public void setA1(Auto a1) {
		this.a1 = a1;
	}
	public Auto getA2() {
		return a2;
	}
	public void setA2(Auto a2) {
		this.a2 = a2;
	}
	public Auto getA3() {
		return a3;
	}
	public void setA3(Auto a3) {
		this.a3 = a3;
	}
	public Auto getA4() {
		return a4;
	}
	*/
}
