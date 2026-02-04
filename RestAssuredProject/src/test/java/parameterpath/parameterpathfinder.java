package parameterpath;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

import org.testng.annotations.Test;

public class parameterpathfinder {

	@Test
	void test1() {
		baseURI = "https://reqres.in/api";
		given().header("x-api-key", "reqres_8c0288ca2e1e4599a0f388d4e93d702a")
		.pathParam("resource", "users")
				.get("/{resource}?page=2")
				.then().statusCode(200)
				.body("data[4].first_name", equalTo("George"))
				.body("data.first_name", hasItems("Rachel", "George")).log().all();

	}

	@Test
	void test2() {
		baseURI = "https://reqres.in/api";
		given().header("x-api-key", "reqres_8c0288ca2e1e4599a0f388d4e93d702a")
		.pathParam("resource", "users")
				.queryParam("page", 2)
				.get("/{resource}?page=2").then().statusCode(200)
				.body("data[4].first_name", equalTo("George"))
				.body("data.first_name", hasItems("Rachel", "George"))
				.log().all();

	}
	
}
