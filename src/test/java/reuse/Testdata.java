package reuse;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlace;
import pojo.Location;

public class Testdata {

	
	public AddPlace addplacepayload(String name, String language,String address ) {
		
		AddPlace p = new AddPlace();
		p.setAccuracy(50);
		p.setAddress(address);
		p.setLanguage(language);
		p.setName(name);
		p.setPhone_number("(+91) 983 893 3937");
		p.setWebsite("http://google.com");
		
		Location l=new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		p.setLocation(l);
		
		List<String> ls= new ArrayList<String>(); 
		ls.add("shop");
		ls.add("late shopp");
		p.setTypes(ls);
		return p;
		
		
	}
	

	public String deletplayload(String placeid) {
		
	return"{\r\n    \"place_id\":\""+placeid+"\"\r\n}";
	
	}
	
	
	
	
	
	
}
