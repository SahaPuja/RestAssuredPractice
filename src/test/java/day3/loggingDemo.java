package day3;


import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import org.testng.annotations.Test;


public class loggingDemo {

	
	
	
	@Test
	public void testCookies() {
		
		
		given()
		
		.when().get("https://www.google.co.in/")
		
		
		.then()
		//.log().all()
		//.log().body();
		//.log().cookies()
		.log().headers();
	}
	
}
