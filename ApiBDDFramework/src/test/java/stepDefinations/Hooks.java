package stepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		stepDefinations m = new stepDefinations();
		if (stepDefinations.placeid == null) {
			m.add_place_payload("Shetty", "French", "Asia");
			m.user_calls_with_http_request("AddPlaceApi", "POST");
			m.verify_place_id_created_maps_to_using("Shetty", "GetPlaceApi");
		}
	}
}
