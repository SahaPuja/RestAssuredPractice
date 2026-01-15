package day8;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;


public class getUserDetail {
	
	@Test
	public void testUserCreation(ITestContext context) {
		
	int ID = (Integer) context.getSuite().getAttribute("ID");
		
		String bToken = "36e312ad6a8577721df3447708ed31810fd0a988fa339d4e3f52f76b7070bd39";
		
		
				given()
		           .headers("Authorization", "Bearer "+bToken)
		           .pathParam("id", ID)
		        .when()
		        	.get("https://gorest.co.in/public/v2/users/{id}")
		        .then()
		        	.statusCode(200)
		        	.log().body();
		
		
		
	
	}

}
