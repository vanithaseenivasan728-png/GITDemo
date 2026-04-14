Feature: Validating E2EAPI Login 

#Login
@Login
Scenario Outline: Verify user is able to login to the E2E application
	Given Login E2EAPI payload with "<userEmail>" "<userPassword>"
	When users calls "LoginE2EAPI" with "POST" http request
	Then the API call got success with status code 200
	And "message" in reponse body is "Login Successfully"
	And verify "token" in response body
	And verify "userId" in response body
	
Examples:
		|userEmail 					|userPassword|
		|vanithaseenivasan@gmail.com|Learning26! |
		
		
#CreateProduct
@CreateProduct
Scenario:Verify user is able to create product
		Given Login E2EAPI payload 
		When users calls "CreateProductE2E" with "POST" http request
		Then the API call got success with status code 201
		And "message" in reponse body is "Product Added Successfully"
		And verify "productId" in response body
		
		
#CreateOrder
@CreateOrder
Scenario:Verify user is able to create product
		Given Login E2EAPI payload to CreateProduct 
		When users calls "CreateOrderE2E" with "POST" http request
		Then the API call got success with status code 201
		And "message" in reponse body is "Order Placed Successfully"
		And verify "productId" in response body
		
#DeleteProduct
@DeleteProduct
Scenario: Verfiy user is able to delete the product
		Given Delete E2EAPI payload 
		When users calls "DeleteProdE2E" with "DELETE" http request
		Then the API call got success with status code 200
		And "message" in reponse body is "Product Deleted Successfully"

#DeleteProduct with ProdID
@DeleteProductwithID
Scenario Outline: Verfiy user is able to delete the product
		Given Delete E2EAPI payload with "<ID>"
		When users calls "DeleteProdE2E" with "DELETE" http request
		Then the API call got success with status code 200
		And "message" in reponse body is "Product Deleted Successfully"

Examples:
		|ID						 |
		|69d8544ef86ba51a65576efb|
		|69d85cbef86ba51a65577a4a|
		|69d85791f86ba51a65577406|
		|69d8592ff86ba51a6557763c|
		|69d85984f86ba51a655776a6|
		|69d85b78f86ba51a655778ea|
		
		
		
		
		
		

		