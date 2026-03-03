package Day1;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {
	
	public static void main (String args[]) {
		ChromeDriver driver = new ChromeDriver();
		
		 driver.get("https://www.google.com");
		 String actual_title = driver.getTitle();
		 
		 if(actual_title.equals("Google")) {
			 System.out.println("True");
			 
		 }
		 else {
			 System.out.println("False");
		 }
		
		
	}

}
