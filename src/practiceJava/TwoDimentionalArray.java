package practiceJava;

public class TwoDimentionalArray {

	public static void main(String[] args) {
		int a =3;
		int b =3;
		
		int table[][] = new int [a][b];
		
		table[0][0]=11;
		table[0][1]=12;
		table[0][2]=13;
		table[1][0]=14;
		table[1][1]=16;
		table[1][2]=15;
		table[2][0]=17;
		table[2][1]=20;
		table[2][2]=19;
		
		System.out.println(table.length);
		
		for(int i=0;i<a;i++) {
			for (int j =0;j<b;j++) {
				System.out.print(" "+table[i][j]);
			}
			System.out.println("   ");
		}

	}

}
