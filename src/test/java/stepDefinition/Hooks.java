package stepDefinition;

import java.io.IOException;

import io.cucumber.java.Before;
import resource.TestData;

public class Hooks {
	
	StepDefinition SD = new StepDefinition();
	
	@Before("@CreateOrder")
	public void beforescenarioOrder() throws IOException {
		if (TestData.tokenn == null) {
			SD.login_e2eapi_payload_with("vanithaseenivasan@gmail.com","Learning26!");
            SD.users_calls_with_http_request("LoginE2EAPI", "POST");
            SD.verify_in_response_body("token");
        }
	}

	@Before("@DeleteProduct")
	public void beforescenario() throws IOException {

		// Step 1: Get token if not present
        if (TestData.tokenn == null) {
        	SD.login_e2eapi_payload_with("vanithaseenivasan@gmail.com","Learning26!");
            SD.users_calls_with_http_request("LoginE2EAPI", "POST");
            SD.verify_in_response_body("token");
        }
       // Step 2: Create product if not present
        if (TestData.productId == null) {
            SD.login_e2eapi_payload();
            SD.users_calls_with_http_request("CreateProductE2E", "POST");
            SD.verify_in_response_body("productId");
        }
    }

}
	
	
	
	

