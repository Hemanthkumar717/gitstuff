package Stepdefinition;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;
import reuse.APIResources;
import reuse.Testdata;
import reuse.Utils;

public class stepdefinition extends Utils{

	//RequestSpecification req;
	RequestSpecification reqt;
	ResponseSpecification res;
	Response responce;
	static String place_ID;
	Testdata data= new Testdata();
	
	@Given("Add Place Payload with {string},{string},{string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {
	    // Write code here that turns the phrase above into concrete actions
	reqt= given().spec(requestseptification()).body(data.addplacepayload(name,language,address));
	
}
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {

	    APIResources ress = APIResources.valueOf(resource);

	    if(method.equalsIgnoreCase("POST")) {
	        responce = reqt.when().post(ress.getResource());
	    }
	    else if(method.equalsIgnoreCase("GET")) {
	        responce = reqt.when().get(ress.getResource());
	    }
	}
	
	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		res =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		//then().spec(res).extract().response();
		
		  int int111  = responce.getStatusCode();
		
		Assert.assertEquals(int111,200);
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyvalue, String Expectedvalue) {
	    // Write code here that turns the phrase above into concrete actions	
	Assert.assertEquals(getjsonpath(responce, keyvalue),Expectedvalue);
}

	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String Expectedname, String resource) throws IOException {

	    place_ID = getjsonpath(responce, "place_id");

	    reqt = given()
	            .spec(requestseptification())
	            .queryParam("place_id", place_ID);

	    user_calls_with_http_request(resource, "GET");

	    String actualname = getjsonpath(responce, "name");
	    Assert.assertEquals(actualname, Expectedname);
	}
	
	
	@Given("Deleteplace Payload")
	public void deleteplace_payload() throws IOException {
	 
		reqt=given()
        .spec(requestseptification()).body(data.deletplayload(place_ID));
		
	}
	
	
	
	
}
