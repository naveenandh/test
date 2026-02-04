package builder;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;

public class authDemo {

	@Test(enabled = false)
	public void basicauth1() {
		RestAssured.baseURI = "http://postman-echo.com";
		String response = given().log().all().auth().preemptive().basic("postman", "password").when().get("basic-auth")
				.then().log().all().assertThat().statusCode(200).extract().response().asString();
		System.out.println(response);
	}

	@Test(enabled = false)
	public void basicauth2() {
		given().auth().preemptive().basic("username", "password").when().get("https://reqres.in/api").then().log().all()
				.statusCode(200);
	}

	@Test(enabled = true)
	public void basicauth3() {
		RestAssured.baseURI = "https://postman-echo.com";
		String response = given().log().all().auth().basic("postman", "password").when().get("basic-auth").then().log()
				.all().assertThat().statusCode(200).extract().response().asString();
		System.out.println(response);
	}

}
