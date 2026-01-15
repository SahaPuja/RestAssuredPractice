package day8;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class createUser {
	
	@Test
	public void testUserCreation(ITestContext context) {
		
	JSONObject js = new JSONObject();
	Faker fk = new Faker();
	
		js.put("name", fk.name().firstName());
		js.put("email", fk.internet().emailAddress());
		js.put("gender", "Male");
		js.put("status", "inactive");
		
		String bToken = "36e312ad6a8577721df3447708ed31810fd0a988fa339d4e3f52f76b7070bd39";
		
		
		int id = given()
		           .body(js.toString())
		           .headers("Authorization", "Bearer "+bToken)
		           .contentType("application/json")
		        .when().post("https://gorest.co.in/public/v2/users")
		        	.jsonPath().getInt("id");
		
		context.getSuite().setAttribute("ID", id);
		System.out.println("ID:"+id);
	
	}

}
