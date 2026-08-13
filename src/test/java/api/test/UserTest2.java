package api.test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userEndPoints;
import api.endpoints.userEndPoints2;
import api.payload.User;
import io.restassured.response.Response;


public class UserTest2 {
	
	Faker fk;
	User userpayload;
	
	//before validation we need to send post request and for that we need data
	@BeforeClass
	public void setup() {
		fk = new Faker();
		userpayload = new User();
		
		userpayload.setId(fk.idNumber().hashCode());
		userpayload.setEmail(fk.internet().emailAddress());
		userpayload.setPassword(fk.internet().password(5,10));
		userpayload.setFirstname(fk.name().firstName());
		userpayload.setLastname(fk.name().lastName());
		userpayload.setUsername(fk.name().username());
		userpayload.setPhone(fk.phoneNumber().cellPhone());
		
		
	}
	
	@Test(priority=1)
	public void testPostUser(){
		
		Response response = userEndPoints2.createUser(userpayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	@Test(priority=2)
	public void getUserByName() {
		
		Response res = userEndPoints2.readUser(this.userpayload.getUsername());//passing the username
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);//when using in assertion we should use getstatus code//testng assertion
		
	}
	
	@Test(priority=3)
	public void updateUser() {
		//updating the record
		userpayload.setFirstname(fk.name().firstName());
		userpayload.setLastname(fk.name().lastName());
		
		
		Response res = userEndPoints2.updateUser(this.userpayload.getUsername(), userpayload);
		res.then().log().all();
		res.then().log().body().statusCode(200);//chai assertion
		
		//checking data after updation
		Response ress = userEndPoints2.readUser(this.userpayload.getUsername());//passing the usernames
		Assert.assertEquals(ress.getStatusCode(), 200);//when using in assertion we should use getstatus code//testng assertion
		
		
	}
	
	@Test(priority=4)
	public void deleteuser() {
		
		Response res = userEndPoints2.deleteUser(this.userpayload.getUsername());//passing the username
		Assert.assertEquals(res.getStatusCode(), 200);
		
	}

}
