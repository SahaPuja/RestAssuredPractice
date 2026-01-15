package day1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import java.util.HashMap;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class HttpRequests2 {
	
	int id=0;
	@Test(priority= 1)
	void getUser() {
		
		given()
		
		
		.when().get("https://fake-json-api.mock.beeceptor.com/companies")
		
		.then()
		.statusCode(200)
		.log().all();
		

	}
	
}