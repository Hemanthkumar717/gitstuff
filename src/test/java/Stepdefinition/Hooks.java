package Stepdefinition;

import java.io.IOException;

import io.cucumber.java.Before;


public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {

	    stepdefinition m = new stepdefinition();
	    if (stepdefinition.place_ID==null) {
	    	m.add_place_payload_with("Shetty", "French", "Asia");
	        m.user_calls_with_http_request("AddPlaceAPI", "POST");
	        m.verify_place_id_created_maps_to_using("Shetty", "getPlaceAPI");
	    }
	}
	
	/*
	
	System.out.println(12345);
	
	*/
	
	
}
