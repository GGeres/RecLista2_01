package view;

import controller.FMultiRec;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FMultiRec mRec = new FMultiRec();
		
		int A = 2;
		int B = 3;
		int MRec = mRec.MultiRec(A, B);
		System.out.println(MRec);		
	}

}
