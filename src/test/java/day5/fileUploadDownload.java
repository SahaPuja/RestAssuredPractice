package day5;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class fileUploadDownload {

	
	@Test
	public void fileUploadValidation() {
		
		
		given()
	    .multiPart("file", new File("C:\\Users\\sahap\\Documents\\test.txt"))
	.when()
	    .post("https://httpbin.org/post")
	.then()
	    .statusCode(200);
	}	
	
	@Test
	public void multipleFileUploadValidation() {
		
		File file1 = new File("C:\\Users\\sahap\\Documents\\test1.txt");
		File file2 = new File("C:\\Users\\sahap\\Documents\\test2.txt");
		given()
	    .multiPart("file",file1)
		.multiPart("file",file2)
	.when()
	    .post("https://httpbin.org/post")
	.then()
	    .statusCode(200);
	
	}	
	

	@Test
	public void fileDownloadValidation() {
		
		
		given()
        .when()
        .get("https://httpbin.org/image/png")
        .then()
        .statusCode(200);
			
			
			
			
	
	}	
}
