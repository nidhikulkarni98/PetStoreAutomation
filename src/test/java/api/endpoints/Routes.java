package api.endpoints;

public class Routes {
	
	//maintaining only URLS
	//not implimenting anything
	
	
 public static  String base_url = "https://petstore.swagger.io/v2";//public so can use anywhere in profect, static cause ca use with class name
 
 //user module
 public static String post_url=base_url+"/user";//since in post request the starting part is same so we took base url and concatinated with end point 
 public static String get_url=base_url+"/user/{username}";
 public static String update_url=base_url+"/user/{username}";
 public static String delete_url=base_url+"/user/{username}";
 
 //store module
 
 
 //pet module
	
	
	

}
