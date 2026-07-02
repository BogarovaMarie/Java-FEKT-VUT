package cz.vutbr.feec.dsa;

public class MujSeznam extends Object {
	
	private Uzel prvni;
	private int velikost;

	public void pridejNaZacatek(int hodnota) {
		// h
		Uzel novy = new Uzel();
		novy.setData(hodnota);
		novy.setDalsi(prvni);
		prvni = novy;
	}

	public int odstranPrvni() {
		// TODO Auto-generated method stub
		int vysledek = prvni.getData();
		prvni = prvni.getDalsi();
		return vysledek;
	}

	public boolean obsahuje(int data) {
		Uzel pomoc = prvni;
		while(pomoc.getData() != data) {
			if(pomoc.getDalsi()==null) {
				return false;
			}
			pomoc=pomoc.getDalsi();
		}
		return true;
	}

	public int velikost() {
		// TODO Auto-generated method 
		Uzel pomoc = prvni;
		while(pomoc!=null) {
		pomoc = pomoc.getDalsi();	
		velikost = velikost + 1;
		}
		return velikost;
	}

	public boolean jePrazdny() {
		if (prvni==null){
		return true;
		}
		return false;
		}
	
	@Override
	public String toString() {
		String vysledek = "[";
		Uzel pomoc = prvni;
		while(pomoc != null) {
			vysledek += pomoc.getData() + ","; 
			pomoc=pomoc.getDalsi();
		}
		return vysledek+ "]";
	}
	
}


