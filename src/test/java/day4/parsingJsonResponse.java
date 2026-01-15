package day4;


import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class parsingJsonResponse {
	
	
	@Test
	public void testJSONResponse() {
		
		
		given().contentType(ContentType.JSON)
		
		.when().get("https://reqres.in/api/users?page=2")
		
		.then()
		.body("data[1].first_name", Matchers.equalTo("Lindsay"));
	
		
		
	}
	
	@Test
		public void testJSONResponsApproach2() {
			
			
			Response res = given().contentType(ContentType.JSON)
			
			.when().get("https://reqres.in/api/users?page=2");
			
			Assert.assertEquals(res.statusCode(), 200);
			Assert.assertEquals(res.jsonPath().get("data[1].first_name").toString(), "Lindsay");
			
			
		}
	
	@Test
	public void testJSONResponsApproach3() {
		
		
		Response res = given().contentType(ContentType.JSON)
		
		.when().get("https://reqres.in/api/users?page=2");
		
		JSONObject js = new JSONObject(res.asString());
		
		for(int i=0; i<js.getJSONArray("data").length(); i++) {
			String first_name=js.getJSONArray("data").getJSONObject(i).get("first_name").toString();
			
			if(first_name.equals("Byron")) {
				System.out.println(first_name+" Found");
				break;
			}
			
			
			
		}
		
		
		
	}

}
