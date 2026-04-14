package resource;

public enum APIResource {
	
	LoginE2EAPI("/api/ecom/auth/login"),
	CreateProductE2E("api/ecom/product/add-product"),
	CreateOrderE2E("https://rahulshettyacademy.com/api/ecom/order/create-order"),
	DeleteProdE2E("/api/ecom/product/delete-product/{productId}");
	
	private String path;

	APIResource(String path) {
		this.path=path;
	}
	
	public String getpath(){
		return path;
	}
	
	

	
	
	

	
	

}
