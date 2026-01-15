package day7;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

public class authentications {
	
	

	@Test
	public void testBasicAuthentication() {
		
		given()
		.auth().basic("postman", "password")
		
		.when().get("https://postman-echo.com/basic-auth")
		
		
		.then()
		.statusCode(200)
		.body("authenticated",Matchers.equalTo(true))
		.log().all();
	
	}
	
	@Test
	public void testDigestAuthentication() {
		
		given()
		.auth().digest("postman", "password")
		
		.when().get("https://postman-echo.com/basic-auth")
		
		
		.then()
		.statusCode(200)
		.body("authenticated",Matchers.equalTo(true))
		.log().all();
	
	}
	
	@Test
	public void testPreEmptiveAuthentication() {
		
		given()
		.auth().preemptive().basic("postman", "password")
		
		.when().get("https://postman-echo.com/basic-auth")
		
		
		.then()
		.statusCode(200)
		.body("authenticated",Matchers.equalTo(true))
		.log().all();
	
	}
	

	@Test
	public void testBearerToken() {
		
		String bToken = System.getProperty("token");
		
		given()
		.headers("Authorization", "Bearer "+bToken)
		
		.when().get("https://api.github.com/user/repos")
		
		
		.then()
		.statusCode(200)
		.log().all();
	
	}
	
	
	@Test(enabled= false)
	public void testOAuth1Authentication() {
		
	
		given()
		.auth().oauth("consumerKey", "consumerSecret", "accessToken", "tokenSecret")
		
		.when().get("url")
		
		
		.then()
		.statusCode(200)
		.log().all();
	
	}
	

	@Test
	public void testOAuth2Authentication() {
		
	
		given()
		.auth().oauth2(System.getProperty("token"))
		
		.when().get("https://api.github.com/user/repos")
		
		
		.then()
		.statusCode(200)
		.log().all();
	
	}
	
	@Test(enabled=false)
	public void testAPIKeyAuthentication() {
		
	
		given()
		.queryParam("apiKey", "")
		
		.when().get("https://api.github.com/user/repos")
		
		
		.then()
		.statusCode(200)
		.log().all();
	
	}
}
