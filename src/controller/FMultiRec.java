package controller;

public class FMultiRec {
	
	public FMultiRec() {
		super();
	}
	
	public int MultiRec(int x, int y) {
		//Condição de Parada
		if(y == 0) {
			return 0;
		} else {
			//Passos
			return x + MultiRec(x, y - 1);
		}
	}
}
