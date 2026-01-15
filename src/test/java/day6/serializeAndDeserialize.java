package day6;

import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class serializeAndDeserialize {
	
	@Test(priority=1)
	public void serialize() throws IOException {
		
		pojo ob = new pojo();
		ob.setName("Puja");
		ob.setJob("QA");
		
		ObjectMapper om = new ObjectMapper();
		String json_dat=om.writerWithDefaultPrettyPrinter().writeValueAsString(ob);
		
		System.out.println(json_dat);
		
	}
	
	@Test(priority=2)
	public void deSerialize() throws IOException {
		
		String json_data="{\r\n"
				+ "  \"name\" : \"Puja\",\r\n"
				+ "  \"job\" : \"QA\"\r\n"
				+ "}";
		
		ObjectMapper om = new ObjectMapper();
		
		pojo ob = om.readValue(json_data, pojo.class);
		
		System.out.println("Name : "+ob.getName());
		System.out.println("Job : "+ob.getJob());
		
	}
	

}
