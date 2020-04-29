package practiceJava;

public class FinallyBlock {

	public static void main(String[] args) {
		int [] a  = new int[4];
		a[1]= 7;
		a[2]=4;
		a[3]=8;
		a[0]=1;
		for(int i =0; i<a.length;i++) {
			System.out.println("index No: "+i+" is: "+a[i]);
			
		}
	  
		
		int[][] b= {{1,2,3},{4,5,6},{7,8,9}};
		for(int i =0;i<b.length;i++) {
			for(int j=0;j<b.length;j++) {
			System.out.print(b[i][j]+" ");
			
			}
			System.out.println("");
		}
			
	}
	}


