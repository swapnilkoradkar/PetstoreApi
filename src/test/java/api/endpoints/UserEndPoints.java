package api.endpoints;

import static io.restassured.RestAssured.given;

import java.net.http.HttpResponse;
import java.util.ResourceBundle;

import api.payloads.UserPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;



public class UserEndPoints {
	/* User EndPoints java
	   Created for perform Create,read,Update,Delete
	 */
	
	static ResourceBundle geturl() {
		ResourceBundle resource=ResourceBundle.getBundle("Routes"); // Stored or load the all properties data
		
		return resource;
	}
	
	public static Response CreateUser(UserPojo payloads) {
		
		String create_url=geturl().getString("create_url");
		Response res=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payloads)
		
		.when()
		.post(create_url);

		return res;

	}
	
	
	public static Response ReadUser(String Username) {
		
		String get_url=geturl().getString("get_url");
				Response res=given()
			.pathParam("Username", Username)
				
				.when()
				.post(get_url);
				
				return res;
			}
	
	public static Response UpdateUser(UserPojo payload,String Username) {
		
		String update_url=geturl().getString("update_url");
			Response res=given()
                .accept(ContentType.JSON)
				.contentType(ContentType.JSON)
				.body(payload)
                 .pathParam("Username", Username)
				.when()
				.put(update_url);
				
				return res;
	}
	
	public static Response DeleteUser(String Username) {
		
		String get_url= geturl().getString("delete_url");//assign for every test to get the properties value
		Response res=given()
				.pathParam("Username", Username)
					
					.when()
					.delete(get_url);
					
					return res;
				
		
	}

}
