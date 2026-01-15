package day7;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class fakerTest {
	
	@Test
	public void generateRandomData() {
	Faker f = new Faker();
	
	String email = f.internet().emailAddress();
	String password = f.internet().password();
	String fName = f.name().firstName();
	String lName = f.name().lastName();
	String nationality = f.nation().nationality();
	
	
	  System.out.println(email);
	  System.out.println(password);
	  System.out.println(fName);
	  System.out.println(lName);
	  System.out.println(nationality);
	  
	  
	  
	}

}
