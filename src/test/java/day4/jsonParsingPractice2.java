package day4;

import org.json.JSONArray;
import org.json.JSONObject;

public class jsonParsingPractice2 {

	public static void main(String[] args) {
		String jsonResponse =
			    "{ \"status\": \"ok\", " +
			    "  \"page\": 1, " +
			    "  \"pageSize\": 2, " +
			    "  \"totalResults\": 5, " +
			    "  \"orders\": [" +
			    "    { " +
			    "      \"orderId\": \"ORD1001\", " +
			    "      \"date\": \"2025-02-01\", " +
			    "      \"customer\": { " +
			    "        \"customerId\": 501, " +
			    "        \"name\": \"Alex\", " +
			    "        \"address\": { " +
			    "          \"street\": \"12 Park Ave\", " +
			    "          \"city\": \"Boston\", " +
			    "          \"zip\": \"02110\" " +
			    "        } " +
			    "      }, " +
			    "      \"items\": [" +
			    "        { " +
			    "          \"productId\": \"P101\", " +
			    "          \"productName\": \"Laptop\", " +
			    "          \"price\": 800, " +
			    "          \"quantity\": 1 " +
			    "        }, " +
			    "        { " +
			    "          \"productId\": \"P205\", " +
			    "          \"productName\": \"Mouse\", " +
			    "          \"price\": 20, " +
			    "          \"quantity\": 2 " +
			    "        } " +
			    "      ], " +
			    "      \"payment\": { " +
			    "        \"method\": \"Card\", " +
			    "        \"status\": \"Completed\", " +
			    "        \"amount\": 840 " +
			    "      } " +
			    "    } " +
			    "  ] " +
			    "}";
		
		
		JSONObject ob = new JSONObject(jsonResponse);
		System.out.println("status : "+ob.getString("status"));
		System.out.println("page : "+ob.getInt("page"));
		System.out.println("pageSize : "+ob.getInt("pageSize"));
		System.out.println("totalResults : "+ob.getInt("totalResults"));
		System.out.println("Order : ");
		
		JSONArray ar = ob.getJSONArray("orders");
		
		for(int i =0; i< ar.length(); i++) {
			JSONObject order = ar.getJSONObject(i);
			System.out.println("orderId : "+order.getString("orderId"));
			System.out.println("date : "+order.getString("date"));
			
			System.out.println("Customer : ");
			
			JSONObject customer = order.getJSONObject("customer");
			System.out.println("customerId : "+customer.getInt("customerId"));
			System.out.println("name : "+customer.getString("name"));
			
			JSONObject address = customer.getJSONObject("address");
			
			System.out.println("address : ");
			
			System.out.println("street : "+address.getString("street"));
			System.out.println("city : "+address.getString("city"));
			System.out.println("zip : "+address.getString("zip"));
	
			System.out.println("items : ");
			
			JSONArray items = order.getJSONArray("items");
			for(int j =0; j< items.length(); j++) {
				JSONObject item = items.getJSONObject(i);
				System.out.println("productId : "+item.getString("productId"));
				System.out.println("productName : "+item.getString("productName"));
				System.out.println("price : "+item.getInt("price"));
				System.out.println("quantity : "+item.getInt("quantity"));
				
			}
			
			System.out.println("payment : ");
			
			JSONObject payment = order.getJSONObject("payment");
			System.out.println("method : "+payment.getString("method"));
			System.out.println("status : "+payment.getString("status"));
			System.out.println("amount : "+payment.getInt("amount"));
			
			
		}
		
	}

}
