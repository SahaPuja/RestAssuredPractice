package day8;

import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class deleteUser {
	@Test
	public void testUserDelete(ITestContext context) {
		
	int ID = (Integer) context.getSuite().getAttribute("ID");
		
		String bToken = "36e312ad6a8577721df3447708ed31810fd0a988fa339d4e3f52f76b7070bd39";
		
		  
				given()
		           .headers("Authorization", "Bearer "+bToken)
		           .pathParam("id", ID)
		        .when()
		        	.delete("https://gorest.co.in/public/v2/users/{id}")
		        .then()
		        	.statusCode(204)
		        	.log().all();
		
		
		
	
	}

}
