package ResTAssuredpacakge;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FirstTestExamples001 {

	@Test
	public void test1() {

		Response response=RestAssured.get("https://reqres.in/api/users?page=2");
    
		System.out.println("statuscode :" +response.getStatusCode());
		System.out.println("get Time : "+response.getTime());
		System.out.println("getStatusline : "+response.getStatusLine());
		System.out.println("getBodyString :"+ response.getBody().asString());
		System.out.println("Getheader "+response.getHeader("content - type"));

		int actualcode =response.getStatusCode();
		Assert.assertEquals(actualcode, 200);
		

	}

}
