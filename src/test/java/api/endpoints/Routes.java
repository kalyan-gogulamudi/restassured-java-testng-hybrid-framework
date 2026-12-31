package api.endpoints;

/* 
Swagger URI --> https://petstore.swagger.io

Create user(Post) : https://petstore.swagger.io/v2/user
Get user (Get): https://petstore.swagger.io/v2/user/{username}
Update user (Put) : https://petstore.swagger.io/v2/user/{username}
Delete user (Delete) : https://petstore.swagger.io/v2/user/{username}

*/

public class Routes {

	public static String base_url="https://petstore.swagger.io/v2" ;
	
	//User module
	
	public static String post_url=base_url+"/user";
    public static String get_url=base_url+"/user/{username}";
    public static String update_url=base_url+"/user/{username}";
    public static String delete_url=base_url+"/user/{username}";

    //Store module

    public static String get_inventory_url=base_url+"/store/inventory";
    public static String post_order_url=base_url+"/store/order";
    public static String get_order_url=base_url+"/store/order/{orderId}";
    public static String delete_order_url=base_url+"/store/order/{orderId}";

    //Pet module

    public static String post_pet_url=base_url+"/pet";
    public static String put_pet_url=base_url+"/pet";
    public static String get_pet_url=base_url+"/pet/{petId}";
    public static String get_pet_by_status_url=base_url+"/pet/findByStatus";
    public static String upload_pet_image_url=base_url+"/pet/{petId}/uploadImage";
    public static String delete_pet_url=base_url+"/pet/{petId}";
    
    
}