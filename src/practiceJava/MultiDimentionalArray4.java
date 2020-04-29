package practiceJava;

public class MultiDimentionalArray4 {
	public static void main(String[] args) {
		
		int a=3;
		int b=4;
		
		int[][] arr = new int[3][4];
		arr[0][0]= 11;
		arr[0][1]= 23;
		arr[0][2]=34;
		arr[0][3] = 77;
	

		
		arr[1][0]= 54;
		arr[1][1]= 32;
		arr[1][2]=76;
		arr[1][3]=88;
		
		arr[2][0]= 32;
		arr[2][1]= 54;
		arr[2][2]=65;
		arr[2][3]=44;
				
		for(int i=0; i<a;i++) {
			for(int j=0;j<b;j++) {
				System.out.print(arr[i][j]+" ");
						}
			System.out.println();
			
		}



		
		
	}
	

}
