package day4;

import org.json.JSONArray;
import org.json.JSONObject;

public class jsonParsingPractice {

	public static void main(String[] args) {

		String jsonResponse =
	            "{ \"status\": \"success\", \"count\": 2, \"students\": [" +
	            " { \"id\": 1, \"name\": \"Alex\", \"age\": 16," +
	            "   \"courses\": [\"Math\", \"Science\"]," +
	            "   \"address\": { \"city\": \"New York\", \"zip\": \"10001\" } }," +
	            " { \"id\": 2, \"name\": \"Sam\", \"age\": 17," +
	            "   \"courses\": [\"English\", \"History\"]," +
	            "   \"address\": { \"city\": \"Chicago\", \"zip\": \"60601\" } }" +
	            "] }";
		
		JSONObject ob = new JSONObject(jsonResponse);
		String status = ob.getString("status");
		int count = ob.getInt("count");
		
		System.out.println("Status : "+status);
		System.out.println("Count : "+count);
		
		JSONArray ar = ob.getJSONArray("students");
		
		for(int i =0; i< ar.length(); i++) {
			JSONObject student = ar.getJSONObject(i);
			
			System.out.println("Student : " +(i+1));
			System.out.println("id : "+student.getInt("id"));
			System.out.println("name : "+student.getString("name"));
			System.out.println("age : "+student.getInt("age"));
			
			JSONArray courses = student.getJSONArray("courses");
			
			System.out.println("Courses : ");
			for(int j=0; j<courses.length(); j++) {
				
				System.out.print(courses.getString(j)+ " ");
				
			}
			System.out.println();
			JSONObject address = student.getJSONObject("address");
			System.out.println("city : "+address.getString("city"));
			System.out.println("zip : "+address.getString("zip"));
			
			System.out.println();
		}

	}

}
