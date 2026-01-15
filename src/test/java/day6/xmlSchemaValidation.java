package day6;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;

public class xmlSchemaValidation {

	
	@Test
	public void testJSONSchema() {
		
		given()
		
		.when().get("https://mocktarget.apigee.net/xml")
		
		
		.then()
		.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("xmlSchema.xsd"));
		
	}

}
