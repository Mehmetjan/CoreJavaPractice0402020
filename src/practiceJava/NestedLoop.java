package practiceJava;

public class NestedLoop {
	
	public static void main(String[] args) {
		
		int a  = 0;
		while (a<8) {
			for (int b=0;b<=4;b++) {
				do {
					System.out.println("a---> "+a+", b---> "+b);
				}while(b>a);
				
				a++;
			}
			
		}
		
		
	}
	
	

}
