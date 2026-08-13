package api.endpoints;

import org.testng.annotations.Test;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

//userendpoints.java 
//created for perform crud operation (create,read,upodate,delete) on user API 

public class userEndPoints {
	
	//so when we create any request it needs body na which is payload. so it is taking that data to create 
	public static Response createUser(User payload){
		
		Response res =given()//storing that response in res variable of response type
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(Routes.post_url);//adding semicolon returns response
		
		return res;//returns response
		
		
}
	
//here we have only pre-requite and also request and no validations.
//this method we will call from testcase by passing payload.
	
	
	
	//read user  by username
	public static Response readUser(String userName){
		
		Response res =given()//storing that response in res variable of response type
		.pathParam("username", userName)//path parameter cause we are reading user through name
		
		
		.when()
		.get(Routes.get_url);//adding semicolon returns response
		
		return res;//returns response
		
		
}
	
	//updateUser, will require username to update as weel ass the body that is request body to update so will need payload
	public static Response updateUser(String userName,User payload){
		
		Response res =given()//storing that response in res variable of response type
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.pathParam("username", userName)
				
				
				.when()
				.put(Routes.update_url);//adding semicolon returns response
				
				return res;//returns response
				
		
		
}
	
	
	//delete user by username
public static Response deleteUser(String userName){
		
		Response res =given()//storing that response in res variable of response type
		.pathParam("username", userName)//path parameter cause we are reading user through name
		
		
		.when()
		.delete(Routes.delete_url);//adding semicolon returns response
		
		return res;//returns response
		
		
}
	
	
	

}
