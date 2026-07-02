package cz.vutbr.dsa.ukol2;

public class Spustitelna {
	public static void main(String[] args) {
		Mapa mojeMapa = new Mapa();
		Auto mojeAuto1 = new Auto("Škoda", 10, 10);
		Auto mojeAuto2 = new Auto("BMW", 100, 10);
		Auto mojeAuto3 = new Auto("Audi", 10, 100);
		Auto mojeAuto4 = new Auto("Tesla", 10, 100);
	
		mojeMapa.addAuto(mojeAuto4);
		mojeMapa.addAuto(mojeAuto3);
		mojeMapa.addAuto(mojeAuto2);
		mojeMapa.addAuto(mojeAuto1);
		mojeMapa.addAuto(new Auto("Seat", 70, 90));
		
		mojeMapa.getAuto(1);
		mojeMapa.getAuto(2);
		mojeMapa.getAuto(3);
		mojeMapa.getAuto(0);
		/*
		m.setA1(a1);
		m.setA2(a2);
		m.setA3(a3);
		m.setA4(a4);
		*/
	
	}
}
