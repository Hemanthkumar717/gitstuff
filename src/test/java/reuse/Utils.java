package reuse;

import java.util.Properties;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	
	 public static RequestSpecification req;
	
	public RequestSpecification requestseptification() throws IOException {
		
		
		if(req==null) {
		
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
		
		//RestAssured.baseURI="https://rahulshettyacademy.com";
		req =new RequestSpecBuilder().setBaseUri(globaldata("baseURI")).addQueryParam("key", "qaclick123")
				.addFilter(RequestLoggingFilter.logRequestTo(log))
				.addFilter(ResponseLoggingFilter.logResponseTo(log))
				.addHeader("Content-Type","application/json").build();
		return req;
		}
		return req;
	}
	
		public static String globaldata(String key) throws IOException {
	
			Properties pro= new Properties();
			FileInputStream fil= new FileInputStream("C:\\Users\\LENOVO\\eclipse-workspace\\APIFramework\\src\\test\\java\\reuse\\global.properties");
			pro.load(fil);
			return pro.getProperty(key);
	}
	
		public String getjsonpath(Response response, String key) {

	    if (response == null)
	        throw new RuntimeException("Response is NULL");

	    String resp = response.asString();

	    if (resp == null || resp.trim().isEmpty())
	        throw new RuntimeException("Response body is EMPTY");

	    return new JsonPath(resp).getString(key);
	}
	

		
	
	
	
	
}
