package stepDefinations;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class stepDefinations extends Utils {
	RequestSpecification res;
	ResponseSpecification resspec;
	Response response;
	TestDataBuild data = new TestDataBuild();
	static String placeid;
	@Given("Add Place Payload with {string} {string} and {string}")
	public void add_place_payload(String name, String language, String address) throws IOException {

		res = given().spec(requestSpecification()).body(data.addplacePayload(name, language, address));
	}

	@When("User Calls {string} with {string} http request")
	public void user_calls_with_http_request(String value, String request) {
		APIResources resourceapi = APIResources.valueOf(value);
		System.out.println(resourceapi.getResource());
		resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

		if (request.equalsIgnoreCase("POST")) {
			response = res.when().post(resourceapi.getResource());
		} else if (request.equalsIgnoreCase("GET")) {
			response = res.when().get(resourceapi.getResource());
		} else if (request.equalsIgnoreCase("DELETE")) {
			response = res.when().delete(resourceapi.getResource());

		}

	}

	@Then("The API call is sucess with status code {int}")
	public void the_api_call_is_sucess_with_status_code(Integer int1) {
		response.then().spec(resspec).extract().response();
		assertEquals(response.statusCode(), 200);
	}

	@Then("{string} in response body is {string}")
	public void is_response_body_is(String keyValue, String Expectedvalue) {

		assertEquals(getJsonPath(response, keyValue), Expectedvalue);
	}

	@Then("Verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		placeid = getJsonPath(response, "place_id");
		res = given().spec(requestSpecification()).queryParam("place_id", placeid);
		user_calls_with_http_request(resource, "GET");
		String actualName = getJsonPath(response, "name");
		assertEquals(actualName, expectedName);

	}
	
	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
		res = given().spec(requestSpecification()).body(data.deletePlacePayload(placeid));
	}

}
