package oppPractice;

public class Setter {
	
	
	private int height=6;
	
	 String color="black";
	 
		public int getHeight() {
			return height;
		}

		public void setHeight(int height) {
			this.height = height;
		}

		public String getColor() {
			return color;
		}

		public void setColor(String color) {
			this.color = color;
		
	}
	
public void donkey() {
	if(height<6) {
		System.out.println("this is small donkey");
	}else {
		System.out.println(" don't know the size");
	}if(color.contentEquals("white")) {
		System.out.println("this is a beautiful donkey");
	}else {
		System.out.println("i don't like this donkey");
	}
	
}
	


}
