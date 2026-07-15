package api.endpoints;

import static io.restassured.RestAssured.given;

import java.net.http.HttpResponse;
import api.payloads.UserPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;



public class UserEndPoints2ForPropertiesfile {
	/* User EndPoints java
	   Created for perform Create,read,Update,Delete
	 */
	
	public static Response CreateUser(UserPojo payloads) {
		
		Response res=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payloads)
		
		.when()
		.post(Routes.create_url);

		return res;

	}
	
	
	public static Response ReadUser(String Username) {
		
				Response res=given()
			.pathParam("Username", Username)
				
				.when()
				.post(Routes.get_url);
				
				return res;
			}
	
	public static Response UpdateUser(UserPojo payload,String Username) {
		
			Response res=given()
                .accept(ContentType.JSON)
				.contentType(ContentType.JSON)
				.body(payload)
                 .pathParam("Username", Username)
				.when()
				.put(Routes.Update_url);
				
				return res;
	}
	
	public static Response DeleteUser(String Username) {
		
		Response res=given()
				.pathParam("Username", Username)
					
					.when()
					.delete(Routes.Delete_url);
					
					return res;
				
		
	}

}
