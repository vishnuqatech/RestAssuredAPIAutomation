package ResTAssuredpacakge;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static   io.restassured.matcher.RestAssuredMatchers.*;
import static  org.hamcrest.Matchers.*;
public class TestExamples002 {

	@Test
	public void test1() {
		
		//Response response=RestAssured.get("https://reqres.in/api/users?page=2");
	    Response response=get("https://reqres.in/api/users?page=2");
		
		System.out.println("statuscode :" +response.getStatusCode());
		System.out.println("get Time : "+response.getTime());
		System.out.println("getStatusline : "+response.getStatusLine());
		System.out.println("getBodyString :"+ response.getBody().asString());
		System.out.println("Getheader "+response.getHeader("content - type"));

		int actualcode =response.getStatusCode();
		Assert.assertEquals(actualcode, 200);
		
		
		
	}
	
	@Test
	public void test2() {
		
		baseURI ="https://reqres.in/api";
	
		given().
		get("/users?page=2").
		then().
		statusCode(200).body("data[1].id", equalTo(8)).
		log().all()	;	
		
		
		
	}
	
	
	
	
}
