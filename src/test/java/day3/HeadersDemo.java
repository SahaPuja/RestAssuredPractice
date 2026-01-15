package day3;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersDemo {
	
	
	@Test
public void testHeader() {
		
		
		given()
		
		.when().get("https://www.google.co.in/")
		
		
		.then()
		.header("Content-Encoding", "gzip")
		.log().all();
	}
	@Test
public void getHeader() {
		
		
		Response res =given()
		
		.when().get("https://www.google.co.in/");
		
		String header = res.getHeader("Content-Type");
		System.out.println("Header-ContentType====="+header);
		
		
		
	}
	
	
	@Test
	public void getAllHeader() {
			
			
			Response res =given()
			
			.when().get("https://www.google.co.in/");
			
			Headers myheaders = res.getHeaders();


			for(Header h : myheaders) {
				
				System.out.println(h.getName()+"   :   "+ h.getValue());
				
				
			}
			
			
			
		}
	
	

}
