package day5;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class parsingXmlResponse {

	
	@Test
	public void testXMLResponse() {
		
		
		given().contentType(ContentType.XML)
		
		.when().get("https://mocktarget.apigee.net/xml")
		
		.then()
		.body("root.firstName", Matchers.equalTo("John"));
	
	}	
	
	@Test
	public void testXMLResponseApproach2() {
		
		
		Response res=given().contentType(ContentType.XML)
		
		.when().get("https://mocktarget.apigee.net/xml");
		
		Assert.assertEquals(res.statusCode(), 200);
		Assert.assertEquals(res.xmlPath().get("root.firstName").toString(), "John");
	
	}	
	

	@Test
	public void testXMLResponseApproach3() {
		
		
		Response res=given().contentType(ContentType.XML)
		
		.when().get("https://mocktarget.apigee.net/xml");
		

			XmlPath ob = new XmlPath(res.asString());
			
			
			
			
	
	}	
}
