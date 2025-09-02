package ResTAssuredpacakge;


import org.testng.annotations.Test;
import io.restassured.RestAssured;


import  io.restassured.RestAssured.*;
import static   io.restassured.matcher.RestAssuredMatchers.*;
import static  org.hamcrest.Matchers.*;
public class GetAndPostExamples01 {
@Test
public void Gettest() {
	
	//Response resposne =get("https://reqres.in/api/users?page=2");
	// Response response=get("https://reqres.in/api/users?page=2");
	
	
	baseURI="https://reqres.in/api";
	
    given().
      get("/users?page=2").
    then().
       statusCode(200).b
      // body("data[4].first_name", equalTo("George")).
    //body(" data.first_name", hasItems("George "," Rachel"));
	
}
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
