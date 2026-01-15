 package day1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import java.util.HashMap;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class HttpRequests {
	
	int id=0;
	@Test(priority= 1)
	void getUser() {
		
		given()
		
		
		.when().get("https://reqres.in/api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page",Matchers.equalTo(2))
		.log().all();
		

	}
	
	@Test(priority= 2)
	void createUser() {
		
		HashMap data = new HashMap();
		data.put("name","Puja");
		data.put("job","tester");
		
		Response res= given().header("x-api-key","reqres-free-v1")
		.contentType("application/json")
		.body(data)
		
		
		.when().post("https://reqres.in/api/users");
		int id = res.jsonPath().getInt("id");
		System.out.println("ID: "+id);
//		.then()
//		.statusCode(201)
//		.log().all();
		}
	
	@Test(priority= 3, dependsOnMethods= {"createUser"})
	void updateUser() {
		
		HashMap data = new HashMap();
		data.put("name","Ayush");
		data.put("job","developer");
		
		given().header("x-api-key","reqres-free-v1")
		.contentType("application/json")
		.body(data)
		
		
		.when().put("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(200)
		.log().all();
		}
		

	@Test(priority= 4, dependsOnMethods= {"createUser"})
	void deleteUser() {
	
		given().header("x-api-key","reqres-free-v1")
		
		.when().delete("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(204)
		.log().all();
		}
}
