package ResTAssuredpacakge;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;
import static   io.restassured.matcher.RestAssuredMatchers.*;
import static  org.hamcrest.Matchers.*;


public class PutPatchAndDeleteExamples {
    @Test
	public void puttest() {
		
JSONObject request = new JSONObject();
		
		request.put("name","morpheus");
		request.put("job","leader");
		
		System.out.println(request.toJSONString());
		
		
		baseURI="https://reqres.in/api/users/2";
		
		
	given(). 
	//	header("Content-Type", "application/json").
        contentType(ContentType.JSON).
        accept(ContentType.JSON).
        body(request.toJSONString()).
    when().
        put("/users/2").
    then().
        statusCode(401).
        log().all();
		
		
		
	}
	@Test
    public void Patchtest() {
		
    	JSONObject request = new JSONObject();
    			
    			request.put("name","morpheus");
    			request.put("job","leader");
    			
    			System.out.println(request.toJSONString());
    			
    			
    			baseURI="https://reqres.in/api/";
    			
    			
    		given(). 
    		//	header("Content-Type", "application/json").
    	        contentType(ContentType.JSON).
    	        accept(ContentType.JSON).
    	        body(request.toJSONString()).
    	    when().
    	        put("/users/2").
    	    then().
    	        statusCode(401).
    	        log().all();
    			
    		}
    		
	@Test
	public void Deletetest() {
		
		
		baseURI="https://reqres.in";
		
		when().
		    delete("/api/users/2").  
		then() .
		   statusCode(401).
		   log().all();
		
		
		
		
		
		
		
		
		
		
		
	}
}
