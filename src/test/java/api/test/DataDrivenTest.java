package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.Utilities.DataProviders;
import api.endpoints.UserEndPoints;
import api.payloads.UserPojo;
import io.restassured.response.Response;

public class DataDrivenTest{
	
	@Test(priority=1 ,dataProvider="Data",dataProviderClass=DataProviders.class)
	void TestPostUser(String UserId, String UserName,String fname,String lname,String useremail,String pwd,String ph) {
		
		UserPojo userpayload =new UserPojo();
		userpayload.setId(Integer.parseInt(UserId));
		userpayload.setUsername(UserName);
		userpayload.setFirstName(fname);
		userpayload.setLastName(lname);
		userpayload.setEmail(useremail);
		userpayload.setPassword(pwd);
		userpayload.setPhone(ph);
		
		
		Response res=UserEndPoints.CreateUser(userpayload);
		Assert.assertEquals(res.getStatusCode(),200);
		res.then().log().all();
		
	}
	
	@Test(priority=2,dataProvider="UserName",dataProviderClass=DataProviders.class)
	void TestDeleteUser(String UserName) {
		
		Response res =UserEndPoints.DeleteUser(UserName);
		
		Assert.assertEquals(res.getStatusCode(),200);
		
		
		
		
	}

}
