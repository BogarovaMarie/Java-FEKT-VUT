package cz.vutbr.dsa.ukol5;

public class Spustitelna {
		public static void main(String[] args) {
			
			
			
			Uzel u1 = new Uzel("U1");
			Uzel u2 = new Uzel("U2");
			Uzel u3 = new Uzel("U3");
			Uzel u4 = new Uzel("U4");
			Uzel u5 = new Uzel("U5");
			Uzel u6 = new Uzel("U6");
			
			u1.pridejSouseda(u2);
			u1.pridejSouseda(u4);
			u1.pridejSouseda(u6);
			
			u2.pridejSouseda(u1);
			u2.pridejSouseda(u3);
			u2.pridejSouseda(u5);
			
			u5.pridejSouseda(u4);
			
			u2.vypisSousedy();
			
		}
		
}
