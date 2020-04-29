package practiceJava;

public class MultiDimentionalArray {

	public static void main(String[] args) {
		int a = 5;
		int b  = 3;
		
		int [][] table = new int [a][b];
		
		table[0][0]=11;
		table[0][1]=12;
		table[0][2]=13;
				
		table[1][0]=21;
		table[1][1]=22;
		table[1][2]=23;
				
		table[2][0]=31;
		table[2][1]=32;
		table[2][2]=33;
		
		table[3][0]=41;
		table[3][1]=42;
		table[3][2]=43;
		
		table[4][0]=45;
		table[4][1]=45;
		table[4][2]=46;
		
		for(int i=0;i<a;i++) {
			for(int j = 0;j<b;j++) {
				System.out.print("  "+table[i][j]);
			}System.out.println(" ");
			
		}
		
		
		
		
	}

}
