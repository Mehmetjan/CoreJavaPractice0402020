package practiceJava;

public class ExceptionHandling {

	public static void main(String[] args) throws Exception{

		
try {
	
	Thread.sleep(2000);
    int b = 10/0;
     System.out.println(b);
     
    } 
	
catch(Exception e) {
	  System.out.println("exeption occured");
	  e.printStackTrace();
       }
   System.out.println("ended");
  
  	}

}
