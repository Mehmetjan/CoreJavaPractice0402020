package oppPractice;

public class Overloading {

	public static void main(String[] args) {
		
    Overloading method = new Overloading();
    method.cat(30);
    method.cat(23,33);
   method.cat(22, 33,11);
    

	
		
		
	}

	
	public int cat(int height) {
		System.out.println(" tall cat hasn't name");
		return height;
	}
	
	public int cat(int height,int weight) {
		System.out.println("tall cat is heavy");
		return weight;
	}
	
	public int cat(int weight,int  speed, int price) {
		System.out.println("this is cat is light");
		return weight;
	}
	
	
}
