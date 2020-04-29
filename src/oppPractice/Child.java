package oppPractice;

public class Child extends Parent{

	
	public void eating() {
		System.out.println("children also eating");
	}

		public void playing() {
			System.out.println("children are playing");
		}
	
	
	public static void main(String[] args) {
		 
		Parent obj1 = new Child();
		obj1.cook();
		obj1.eating();
		
		Parent obj3  = new Parent();
		obj3.eating();
		
		
		
		 
	}

}
