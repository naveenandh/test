package restTools;

//import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class RestPut 
{

	@Test
	public void num()
	{
	JSONObject request = new JSONObject();
	request.put("name","naveen");
	request.put("id","123");
	
	given().header("Content-Type","application/json").
	header("x-api-key", "reqres_8c0288ca2e1e4599a0f388d4e93d702a")
	.body(request.toJSONString()).when().put("https://reqres.in/api/users/2").then()
	.statusCode(200).log().all();
	}
	
}
