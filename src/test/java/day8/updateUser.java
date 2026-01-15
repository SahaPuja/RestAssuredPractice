package day8;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class updateUser {
	
	
	@Test
	public void testUserUpdate(ITestContext context) {
		
		int ID = (Integer) context.getSuite().getAttribute("ID");
		System.out.println("ID="+ID);
		
	JSONObject js = new JSONObject();
	Faker fk = new Faker();
	
		js.put("name", fk.name().firstName());
		js.put("email", fk.internet().emailAddress());
		js.put("gender", "male");
		js.put("status", "inactive");
		
		String bToken = "36e312ad6a8577721df3447708ed31810fd0a988fa339d4e3f52f76b7070bd39";
		
		
				given()
		           .body(js.toString())
		           .headers("Authorization", "Bearer "+bToken)
		           .contentType("application/json")
		           . pathParam("id", ID)
		        .when()
		        	.put("https://gorest.co.in/public/v2/users/{id}")
		        .then()
		        	.statusCode(200)
		        	.log().all();
		        
		
		
	
	
	}

}
