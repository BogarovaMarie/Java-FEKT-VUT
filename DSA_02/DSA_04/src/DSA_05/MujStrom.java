package DSA_05;

public class MujStrom {
	private Uzel koren;
	
	public void vloz(int hodnota) {
		if (koren==null) {
			koren = new Uzel();
			koren.setData(hodnota);
			return;
		}
		Uzel pomoc = koren;
		for (;;) {
			if(hodnota == pomoc.getData()) {
				return;
			} else if (hodnota <= pomoc.getData()) {
				//je misto vlevo?
				if (pomoc.getLevy()==null) {
					//vlozim
					Uzel novy = new Uzel();
					novy.setData(hodnota);
					pomoc.setLevy(novy);
					return;
				} else {
					//neni tam misto
					pomoc = pomoc.getLevy();
				}
			} else {
				//vetsi
				//je misto vpravo?
				if (pomoc.getPravy()==null) {
					//vlozim
					Uzel novy = new Uzel();
					novy.setData(hodnota);
					pomoc.setPravy(novy);
					return;
				} else {
					//neni tam misto
					pomoc = pomoc.getPravy();
				}
			}
			
		}
	}
	//SHIFT+ALT+R
	public void vypisInOrder() {
		// TODO Auto-generated method stub
		vypisInOrder(koren);
	}

	private void vypisInOrder(Uzel u) {
		// TODO Auto-generated method stub
		if (u == null) {
			return;
		}
		vypisInOrder(u.getLevy());
		System.out.println(u.getData()+ " ");
		vypisInOrder(u.getPravy());
	}

	public void vypisPostOrder() {
		// TODO Auto-generated method stub
		vypisPostOrder(koren);
	}

	private void vypisPostOrder(Uzel u) {
		// TODO Auto-generated method stub¨
		if (u == null) {
			return;
		}
		vypisPostOrder(u.getLevy());
		vypisPostOrder(u.getPravy());
		System.out.println(u.getData()+ " ");
	}

	public void vypisPreOrder() {
		// TODO Auto-generated method stub
		vypisPreOrder(koren); 
	}

	private void vypisPreOrder(Uzel u) {
		// TODO Auto-generated method stub
		if (u == null) {
			return;
		}
		System.out.println(u.getData()+ " ");
		vypisPreOrder(u.getLevy());
		vypisPreOrder(u.getPravy());
		
		
		
	}
	//vytvorit metodu vypis v reverznim poradi
	   void vytiskniVReverznimPoradi(Uzel uzel) {
	        if (uzel == null) {
	            return;
	        }

	        // First recur on right subtree
	        vytiskniVReverznimPoradi(uzel.getPravy());

	        // Then print the data of node
	        System.out.print(uzel.getData() + " ");

	        // Finally recur on left subtree
	        vytiskniVReverznimPoradi(uzel.getLevy());
	    }

	    // Wrapper method to call the printReverse method
	    void vytiskniVReverznimPoradi() {
	        vytiskniVReverznimPoradi(koren);
	    }

	public boolean jePrazdny() {
		// TODO Auto-generated method stub
		return koren == null;
	}
	
	public boolean contains(int cislo) {
        return containsRekurzivni(koren, cislo);
    }

    private boolean containsRekurzivni(Uzel uzel, int cislo) {
        if (uzel == null) {
            return false; // Nenalezeno
        }
        if (cislo == uzel.getData()) {
            return true; // Nalezeno
        }
        if (cislo < uzel.getData()) {
            return containsRekurzivni(uzel.getLevy(), cislo); // Hledani v levem podstromu
        } else {
            return containsRekurzivni(uzel.getPravy(), cislo); //  Hledani v pravem podstromu
        }
    }

	
	//vypsat vsechny posledni listy stromu/posledni radek
	public void vypisListyStromu() {
		// TODO Auto-generated method stub
		vypisListyStromu(koren);
	}

	private void vypisListyStromu(Uzel u) {
		// TODO Auto-generated method stub¨
		if (u == null) {
			return;
		}
		vypisListyStromu(u.getLevy());
		vypisListyStromu(u.getPravy());
		if(u.getLevy()==null &&u.getPravy()==null)
		System.out.println(u.getData());
	}
}

