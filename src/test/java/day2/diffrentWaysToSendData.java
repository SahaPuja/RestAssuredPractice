package day2;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class diffrentWaysToSendData {

	@Test(priority= 1)
	void createUserUsingHashmap() {
		
	HashMap data = new HashMap();
	
	data.put("name","Puja");
	data.put("location","India");
	data.put("phone","123456");
	
	String[]  course= {"Python", "Java"};
	
	data.put("courses",course);
	
	given()
	.contentType("application/json")
	.body(data)
	
	
	.when().post("http://localhost:3000/students")
	
	.then()
	.statusCode(201)
	.body("name", Matchers.equalTo("Puja"))
	.body("location", Matchers.equalTo("India"))
	.body("courses[0]", Matchers.equalTo("Python"))	
	.log().all();
	}
	
	@Test(priority= 2)
	void createUserUsingOrgJson() {
		
	JSONObject data = new JSONObject();
	
	data.put("name","Ayush");
	data.put("location","USA");
	data.put("phone","123456");
	
	String[]  course= {"JIRA", "Appium"};
	
	data.put("courses",course);
	
	given()
	.contentType("application/json")
	.body(data.toString()  )
	
	
	.when().post("http://localhost:3000/students")
	
	.then()
	.statusCode(201)
	.body("name", Matchers.equalTo("Ayush"))
	.body("location", Matchers.equalTo("USA"))
	.body("courses[0]", Matchers.equalTo("JIRA"))	
	.log().all();
	}
	
	@Test(priority= 4)
	void createUserUsingExternalJsonFile() throws FileNotFoundException {
		
	File file = new File(".\\body.json");
	FileReader fr = new FileReader(file);
	JSONTokener jt = new JSONTokener(fr);
	JSONObject data = new JSONObject(jt);
	
	given()
	.contentType("application/json")
	.body(data.toString())
	
	
	.when().post("http://localhost:3000/students")
	
	.then()
	.statusCode(201)
	.body("name", Matchers.equalTo("Bably"))
	.body("location", Matchers.equalTo("Kolkata"))
	.body("courses[1]", Matchers.equalTo("GIT"))	
	.log().all();
	}
	
	@Test(priority= 3)
	void createUserUsingPojo() {
		
	pojo data = new pojo();
	
	data.setName("Rahul");
	data.setLocation("Africa");
	data.setPhone("123456");
	
	String[]  course= {"Cypress", "Javascript"};
	
	data.setCourses(course);
	
	given()
	.contentType("application/json")
	.body(data)
	
	
	.when().post("http://localhost:3000/students")
	
	.then()
	.statusCode(201)
	.body("name", Matchers.equalTo("Rahul"))
	.body("location", Matchers.equalTo("Africa"))
	.body("courses[0]", Matchers.equalTo("Cypress"))	
	.log().all();
	}
}
