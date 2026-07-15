package api.endpoints;

/*put all url in this class file 
 *  Base url = https://petstore.swagger.io/v2/swagger.json
  create user(post) = https://petstore.swagger.io/v2/user/createWithList
  get user (get)= https://petstore.swagger.io/v2/user/denver
  update user(put) = https://petstore.swagger.io/v2/user/denver
  delete user(delete)=https://petstore.swagger.io/v2/user/denver
 */
public class Routes {
	
	//User Module https://petstore.swagger.io/v2/user

	public static String base_url = "https://petstore.swagger.io/v2";
	
	public static String  create_url=base_url+"/user";
	public static String get_url= base_url+"/user/{Username}";
	public static String Update_url=base_url+"/user/{Username}";
	public static String Delete_url=base_url+"/user/{Username}";

	
	//Here you create other module url's
	

}
