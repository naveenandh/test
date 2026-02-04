package builder;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class bearersample {
	
	@Test
	public void one()
	{
	RestAssured.baseURI ="http://api.github.com";
	RestAssured.basePath="/users/naveenandh/repos";
	
	RequestSpecification requestspec = RestAssured.given();
	requestspec.header("Authorization", "Bearer ");
	
	Response response = requestspec.get();
	
	JsonPath jsonpath = response.jsonPath();
	String reposname = jsonpath.getString("name");
	
	System.out.println(reposname);
	
	Assert.assertEquals(response.statusCode(), 200);
	
	}

}
