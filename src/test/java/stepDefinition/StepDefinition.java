package stepDefinition;
import io.restassured.response.Response;
import resource.TestData;
import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;

import org.junit.Assert;

import static io.restassured.RestAssured.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.Login;
import resource.APIResource;
import resource.Payloads;
import resource.Utils;



public class StepDefinition extends Utils{
	
	RequestSpecification Req;
	ResponseSpecification Response;
	static Response Res;
	Payloads payload = new Payloads();
	

	@Given("Login E2EAPI payload with {string} {string}")
	public void login_e2eapi_payload_with(String userEmail, String userPassword) throws IOException {
	    // Write code here that turns the phrase above into concrete actions	
	     Req = given().spec(requestSpecification()).header("Content-Type", "application/json").
	    		 body(payload.LoginPayload(userEmail,userPassword));     
	}
	
	@When("users calls {string} with {string} http request")
	public void users_calls_with_http_request(String path, String method) {
	    // Write code here that turns the phrase above into concrete actions
		APIResource resourceApi = APIResource.valueOf(path);
		
//		Response = new ResponseSpecBuilder().expectStatusCode(200).
//					expectContentType(ContentType.JSON).build();
		
		if(method.equalsIgnoreCase("POST")) {
		  Res = Req.when().post(resourceApi.getpath());
		  System.out.println(resourceApi.getpath());
		  System.out.println(Res.asString());
		}
		else if(method.equalsIgnoreCase("DELETE")) {
			Res = Req.when().delete(resourceApi.getpath());
			System.out.println(resourceApi.getpath());
			System.out.println(Res.asString());
		}   
	}
	
	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(int ExpectedStatuscode) {
	    // Write code here that turns the phrase above into concrete actions
	   Assert.assertEquals(ExpectedStatuscode,Res.getStatusCode());
	}
	
	@Then("{string} in reponse body is {string}") 
	public void in_reponse_body_is(String Keyvalue, String Expectedvalue) {
	    // Write code here that turns the phrase above into concrete actions
		assertEquals(Expectedvalue,getJsonPath(Res,Keyvalue)); 	
	}
	
	@Then("verify {string} in response body")
	public void verify_in_response_body(String Keyvalue) {
		// Write code here that turns the phrase above into concrete actions
		TestData.tokenn=getJsonPath(Res,"token");
		TestData.userId=getJsonPath(Res,"userId");
		if(getJsonPath(Res,"productId") != null){
		    TestData.productId = getJsonPath(Res,"productId");
		}
	}
	
	//Create Product
	@Given("Login E2EAPI payload")
	public void login_e2eapi_payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions	
		Req = given().spec(requestSpecification()).header("Authorization", TestData.tokenn).param("productName", "qwerty").param("productAddedBy", TestData.userId)
										.param("productCategory", "fashion").param("productSubCategory", "shirts").param("productPrice", "11500")
										.param("productDescription", "Addias Originals").param("productFor", "women")
										.multiPart("productImage", new File("C:\\Users\\vanit\\Desktop\\OIP.jpg"));
	}
	
	//Create Order
	@Given("Login E2EAPI payload to CreateProduct")
	public void login_e2eapi_payload_to_create_product() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
	    Req = given().spec(requestSpecification()).header("Authorization", TestData.tokenn).header("Content-Type","application/json")
	    		.body(payload.OrderPayload());
	}
	
	//Delete Product
	@Given("Delete E2EAPI payload")
	public void delete_e2eapi_payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
	    Req = given().spec(requestSpecification()).header("Authorization", TestData.tokenn).pathParam("productId", TestData.productId);
	}
	
	@Given("Delete E2EAPI payload with {string}")
	public void delete_e2eapi_payload_with(String ID) throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		Req = given().spec(requestSpecification()).header("Authorization", TestData.tokenn).pathParam("productId", ID);
	}

	
}
