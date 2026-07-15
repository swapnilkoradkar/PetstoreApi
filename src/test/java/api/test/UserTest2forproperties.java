package api.test;

import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2ForPropertiesfile;
import api.payloads.UserPojo;
import io.restassured.response.Response;
import net.datafaker.Faker;

public class UserTest2forproperties {
	
	Faker fak;
	UserPojo data;
	
	public Logger logger;
	@BeforeClass
	void BaseData() {
		
		
		 fak=new Faker();
		
		 data=new UserPojo();
		data.setId(fak.idNumber().hashCode());
		data.setUsername(fak.name().username());
		data.setFirstName(fak.name().firstName());
		data.setLastName(fak.name().lastName());
		data.setEmail(fak.internet().emailAddress());
		data.setPassword(fak.internet().password(5,10));
		data.setPhone(fak.phoneNumber().cellPhone());
		
		 logger=LogManager.getLogger(this.getClass());
			
	}
	
	@Test
	void testpostUser() {
		logger.info("****************user post test******************");
		Response res=UserEndPoints2ForPropertiesfile.CreateUser(data);
		res.then().log().all();
		Assert.assertEquals(res.statusCode(),200);
		logger.info("****************user craete******************");
	}
	
 
	@Test
	void testgetUser() {
		logger.info("****************user get test******************");
		Response res=UserEndPoints2ForPropertiesfile.ReadUser(this.data.getUsername());
		res.then().log().all();
		logger.info("****************user get******************");
	}
	@Test
	void testupdateUser(String Username) {
		logger.info("****************user update test******************");
		data.setFirstName(fak.name().firstName());
		data.setLastName(fak.name().lastName());
		data.setEmail(fak.internet().emailAddress());
		    
			Response res=UserEndPoints2ForPropertiesfile.UpdateUser(data,this.data.getFirstName());
			res.then().log().all();
			Assert.assertEquals(res.getStatusCode(), 200);
			logger.info("****************upadate user******************");	
	}
	
	//@Test
	void testDeleteUser(String Username) {
		logger.info("****************user Delete test******************");
		Response res=UserEndPoints2ForPropertiesfile.DeleteUser(Username);
		Assert.assertEquals(res.getStatusCode(),200);
		logger.info("****************user Deleted******************");
	}

}
