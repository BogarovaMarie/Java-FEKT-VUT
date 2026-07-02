package cz.vutbr.dsa.hraCisla;

import java.util.HashSet;

public class Spustitelna {

	public static void main(String[] args) {
		HraCisla b1 = new HraCisla();
		b1.posun(HraCisla.NAHORU);
		
		HraCisla b2 = new HraCisla();
		b2.posun(HraCisla.NAHORU);
		//b2.posun(HraCisla.DOLU);

		System.out.println(b1);
		System.out.println(b2);
		
		HashSet<HraCisla> mnozina = new HashSet<>();
		mnozina.add(b1);
		mnozina.add(b2);
		
		System.out.println(b1.hashCode());
		System.out.println(b2.hashCode());
		System.out.println(b1.equals(b2));
		System.out.println(b2.equals(b1));
		
		System.out.println(mnozina.size());
	}

}
