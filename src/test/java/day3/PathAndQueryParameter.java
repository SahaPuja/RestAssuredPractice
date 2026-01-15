package day3;


import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import org.testng.annotations.Test;


public class PathAndQueryParameter {
	@Test
	public void testPathAndQueryParameter() {
	given()
	.header("x-api-key","reqres-free-v1")
	.pathParam("mypath", "users")
	.queryParam("page", 2)
	.queryParam("id", 5)
	
	.when()
	.get("https://reqres.in/api/{mypath}")
	
	.then()
	.statusCode(200);
	
	}
}
