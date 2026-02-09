package reuse;

//enum is a special class in Java which has a collection of constants or methods

public enum APIResources {


    AddPlaceAPI("/maps/api/place/add/json"),
    getPlaceAPI("/maps/api/place/get/json"),
    deletePlaceAPI("/maps/api/place/delete/json");

    private String resource;

    // constructor
    APIResources(String resource) {
        this.resource = resource;
    }

    // getter method
    public String getResource() {
        return resource;
    }
	
	
    /*
    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String string, String string2)
    
	*/
	
	
}
