package day6;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.given;

public class jsonSchemaValidation {
	
	@Test
	public void testJSONSchema() {
		
		given()
		
		.when().get("https://fake-json-api.mock.beeceptor.com/companies")
		
		
		.then()
		.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonSchema.json"));
		
	}

}
