package day3;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;


import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookiesDemo {
	
	@Test
	public void testCookies() {
		
		
		given()
		
		.when().get("https://www.google.co.in/")
		
		
		.then()
		.cookie("AEC", "AVcja2d5M1eBXTaythOoMA0mwUkCoJuSyK_Xbe6gSsAs6Y0VaIdERIHx_ew")
		.log().all();
	}
	
	@Test
	public void getCookies() {
		
		
		Response res=given()
		
		.when().get("https://www.google.co.in/");
		
		String cookie = res.getCookie("AEC");
		System.out.println("AEC_Cookie == "+ cookie);
		
		
		
	}
	
	@Test
	public void getAllCookies() {
		
		
		Response res=given()
		
		.when().get("https://www.google.co.in/");
		
		Map<String, String> map_cookie= res.getCookies();
		
		
		for(String k : map_cookie.keySet()) {
			
			String cookie_val = res.getCookie(k);
			System.out.println(k+"   :    "+cookie_val);
		}
		
		
	}

}
