package restTools;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RestGet {

	@Test(enabled = true)
	void num1() {
		baseURI = "https://reqres.in/api";
		given().header("x-api-key", "reqres_8c0288ca2e1e4599a0f388d4e93d702a").get("/users?page=2").then()
				.statusCode(200).log().all();
	}

	@Test(enabled = false)
	void num2() {
		RequestSpecification httpRequest = RestAssured.given();
		httpRequest.header("x-api-key", "reqres_8c0288ca2e1e4599a0f388d4e93d702a");
		httpRequest.baseUri("https://reqres.in/api");
		Response response = httpRequest.get("/users?page=2");

		System.out.println(response.getBody().asString());
		System.out.println(response.getStatusCode());

		System.out.println(response.getStatusLine());
		System.out.println(response.getHeader("content-type"));

		int code = response.getStatusCode();
		Assert.assertEquals(code, 200);
	}

	@Test(enabled = false)
	void test1() {
		baseURI = "https://reqres.in/api";
		given().header("x-api-key", "reqres_8c0288ca2e1e4599a0f388d4e93d702a").get("/users?page=2").then()
				.statusCode(200).body("data[4].first_name",equalTo("George"))
				.body("data.first_name",hasItems("Rachel", "George"));
	}
	
	
}
