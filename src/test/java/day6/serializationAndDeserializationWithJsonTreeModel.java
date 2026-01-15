package day6;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class serializationAndDeserializationWithJsonTreeModel {
@Test
	public void serializationDeserialization() throws JsonMappingException, JsonProcessingException {
		// Below is a sample json we want to post
		//{
		//	  "user": {
		//		    "id": 1,
		//		    "name": "Alex",
		//		    "skills": ["Java", "Python"]
		//		  }
		//		}
		
ObjectMapper om = new ObjectMapper();

ObjectNode user = om.createObjectNode();

user.put("id", 1);
user.put("name","Alex");

ArrayNode skills = user.putArray("skills");

skills.add("Java");
skills.add("Python");
String json_data="";

json_data = om.writerWithDefaultPrettyPrinter().writeValueAsString(user);


System.out.println(json_data);

JsonNode node = om.readTree(json_data);
System.out.println("id : "+node.get("id").asText());
System.out.println("name : "+node.get("name").asText());
System.out.println("skills : ["+node.get("skills").get(0).asText()+", "+node.get("skills").get(1).asText()+"]");

}


@Test
public void serializationDeserializationPractice1() throws JsonMappingException, JsonProcessingException {
	// Below is a sample json we want to post
	//{
	//	  "studentId": 101,
	//	  "name": "John Doe",
	//	  "age": 16,
	//	  "subjects": ["Math", "Science", "English"],
	//	  "address": {
	//	    "city": "Mumbai",
	//	    "zip": "12345"
	//	  }
	//	}
	
	ObjectMapper mapper = new ObjectMapper();
	
	ObjectNode student = mapper.createObjectNode();
	
	student.put("studentId", 101);
	student.put("name", "John Doe");
	student.put("age", 16);
	
ArrayNode subjects = student.putArray("subjects");
subjects.add("Maths");
subjects.add("Science");
subjects.add("English");

ObjectNode address = mapper.createObjectNode();
address.put("city", "Mumbai");
address.put("zip", "12345");

student.put("address", address);

String jsonData = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(student);

System.out.println(jsonData);


JsonNode node = mapper.readTree(jsonData);

System.out.println("studentId : "+node.get("studentId").asText());
System.out.println("name : "+node.get("name").asText());
System.out.println("age : "+node.get("age").asText());
System.out.println("subjects : ["+node.get("subjects").get(0).asText()+", "+
		node.get("subjects").get(1).asText()+", "+node.get("subjects").get(2).asText()+"]");
System.out.println("address : \n"+"city : "+student.get("address").get("city")+", zip : "+student.get("address").get("zip"));


	

}

}


