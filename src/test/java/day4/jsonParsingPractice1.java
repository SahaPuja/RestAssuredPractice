package day4;

import org.json.JSONArray;
import org.json.JSONObject;

public class jsonParsingPractice1 {

	public static void main(String[] args) {

		String jsonResponse =
			    "{ \"success\": true, " +
			    "  \"appVersion\": \"3.2.1\", " +
			    "  \"users\": [" +
			    "    { " +
			    "      \"userId\": 201, " +
			    "      \"username\": \"alex99\", " +
			    "      \"roles\": [\"ADMIN\", \"EDITOR\"], " +
			    "      \"profile\": { " +
			    "        \"email\": \"alex@mail.com\", " +
			    "        \"active\": true, " +
			    "        \"preferences\": { " +
			    "          \"theme\": \"dark\", " +
			    "          \"notifications\": true " +
			    "        } " +
			    "      }, " +
			    "      \"loginHistory\": [" +
			    "        { \"date\": \"2025-01-05\", \"ip\": \"192.168.1.10\" }, " +
			    "        { \"date\": \"2025-01-07\", \"ip\": \"192.168.1.15\" } " +
			    "      ] " +
			    "    }, " +
			    "    { " +
			    "      \"userId\": 202, " +
			    "      \"username\": \"sam_dev\", " +
			    "      \"roles\": [\"USER\"], " +
			    "      \"profile\": { " +
			    "        \"email\": \"sam@mail.com\", " +
			    "        \"active\": false, " +
			    "        \"preferences\": { " +
			    "          \"theme\": \"light\", " +
			    "          \"notifications\": false " +
			    "        } " +
			    "      }, " +
			    "      \"loginHistory\": [] " +
			    "    } " +
			    "  ] " +
			    "}";
		
		JSONObject ob = new JSONObject(jsonResponse);
		System.out.println("success : "+ob.getBoolean("success"));
		System.out.println("appVersion : "+ob.getString("appVersion"));
		
		System.out.println("users : ");
		
		JSONArray users = ob.getJSONArray("users");
		for(int i =0; i<users.length(); i++) {
			JSONObject user= users.getJSONObject(i);
			System.out.println("userId : "+user.getInt("userId"));
			System.out.println("username : "+user.getString("username"));
			
			System.out.println("roles : ");
			
			JSONArray roles = user.getJSONArray("roles");
			for(int j=0; j<roles.length(); j++) {
				System.out.print(roles.getString(j)+" ");
			}
			System.out.println();
			
			System.out.println("profile : ");
			
			JSONObject profile = user.getJSONObject("profile");
			System.out.println("email : "+profile.getString("email"));
			System.out.println("active : "+profile.getBoolean("active"));
			
			System.out.println("preferences : ");
			
			JSONObject preferences = profile.getJSONObject("preferences");
			System.out.println("theme : "+preferences.getString("theme"));
			System.out.println("notifications : "+preferences.getBoolean("notifications"));
			
			System.out.println("loginHistory : ");
			
			JSONArray loginHistory = user.getJSONArray("loginHistory");
			for( int k=0; k<loginHistory.length(); k++) {
				JSONObject lgHis= loginHistory.getJSONObject(k);
			
				System.out.print("[date : "+lgHis.getString("date")+ ", ");
				System.out.println("ip : "+lgHis.getString("ip")+"]");
			}
			System.out.println();
		}
		
		
	}

}
