package cz.vutbr.dsa.hraCisla;

public class HraCisla {
	public static final int NAHORU = 0;
	public static final int DOLU = 1;
	public static final int DOLEVA = 2;
	public static final int DOPRAVA = 3;
	
	private int pozicePrazdneX = 2; // pozice prazdneho na ose X
	private int pozicePrazdneY = 2; // pozice prazdneho na ose Y
	private int[][] data = new int[][] {{1,2,3}, {4,5,6}, {7,8,0}};
	
	public static void main(String[] args) {
		HraCisla h = new HraCisla();
		h.posun(NAHORU);
	}

	public void posun(int smer) {
		if(smer == NAHORU) {
			// Pohybuji jokoby prazdnym polickem
			data[pozicePrazdneY][pozicePrazdneX] = data[pozicePrazdneY - 1][pozicePrazdneX]; 
			data[pozicePrazdneY - 1][pozicePrazdneX] = 0; 
			pozicePrazdneY--;
			}
		else if (smer == DOLEVA && pozicePrazdneX > 0) { // left
				data[pozicePrazdneY][pozicePrazdneX] = data[pozicePrazdneY][pozicePrazdneX-1];
				data[pozicePrazdneY][pozicePrazdneX-1] = 0;
				pozicePrazdneX--;
			}
		else if (smer == DOPRAVA && pozicePrazdneX < 2) { // right
				data[pozicePrazdneY][pozicePrazdneX] = data[pozicePrazdneY][pozicePrazdneX+1];
				data[pozicePrazdneY][pozicePrazdneX+1] = 0;
				pozicePrazdneX++;
			}	
		else if (smer == DOLU && pozicePrazdneY < 2) { // down
				data[pozicePrazdneY][pozicePrazdneX] = data[pozicePrazdneY+1][pozicePrazdneX];
				data[pozicePrazdneY+1][pozicePrazdneX] = 0;
				pozicePrazdneY++;
			}
	}
}
