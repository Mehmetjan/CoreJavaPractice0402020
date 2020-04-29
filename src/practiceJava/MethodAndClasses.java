package practiceJava;

public class MethodAndClasses {
	 static int aa = 44;

	public static void main(String[] args) {
		int a = 23;
		int b = 32;
		int aa = 33;

  System.out.println(a == b );
  System.out.println(a== 20 || b== 32);
  System.out.println(a == 23 && b==33);
  System.out.println( a == 23 && b==32);
  System.out.println(new MethodAndClasses().a(4,3));
  System.out.println(aa);
  
  MethodAndClasses cc = new MethodAndClasses();
  cc.a(2,3);
	}
  
    Integer a (int b, int c) {
	  
	  int annp = b+c;
	  System.out.println(annp);
	  
	  calledMethod();
	  return annp;
	  
	  
  }
    
    
    
   void calledMethod(){
	   
	   System.out.println("this is called on main method");
    	
    }

	}
  
  

	


