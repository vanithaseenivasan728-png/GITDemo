package resource;

import java.util.ArrayList;
import java.util.List;

import pojo.Login;
import pojo.OrderList;
import pojo.Orders;

public class Payloads {

	public Login LoginPayload(String userEmail, String userPassword) {
		Login login = new Login();
		login.setUserEmail(userEmail);
		login.setUserPassword(userPassword);
		return login;
	}
	
	public Orders OrderPayload() {
		
		//create orderlist object
		OrderList orderlist = new OrderList();
		orderlist.setCountry("India");
		orderlist.setProductOrderedId(TestData.productId);
		
		//create list object
		List<OrderList> list = new ArrayList<>();
		list.add(orderlist);
		
		//create main request
		Orders orders = new Orders();
		orders.setOrders(list);
		return orders;
	}
	
	
	
	
	
	
	
	
}
