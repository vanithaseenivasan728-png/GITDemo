package resource;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {

	public static RequestSpecification Request;
	public RequestSpecification requestSpecification() throws IOException {
		if(Request==null) {
			PrintStream log = new PrintStream(new FileOutputStream("Logging.txt"), true, "UTF-8");
			Request=  new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl"))
					  .addFilter(RequestLoggingFilter.logRequestTo(log))
					  .addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
			return Request;
		}
		return Request;
	}
	
	public static String getGlobalValue(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\vanit\\eclipse-workspace\\E2EFlow\\src\\test\\java\\resource\\global.properties");
		prop.load(fis);
		return prop.getProperty(key);
	}
	
	public String getJsonPath(Response Res, String key)
	{
		String resp=Res.asString();
		JsonPath js = new JsonPath(resp);
	    return js.getString(key);
	}
	
}
