package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payloads.Order;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints2 {

	private static ResourceBundle getRoutes() {
		return ResourceBundle.getBundle("routes");
	}

	public static Response getInventory() {
		return given()
				.accept(ContentType.JSON)
			.when()
				.get(getRoutes().getString("get_inventory_url"));
	}

	public static Response createOrder(Order payload) {
		return given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.post(getRoutes().getString("post_order_url"));
	}

	public static Response getOrder(int orderId) {
		return given()
				.pathParam("orderId", orderId)
			.when()
				.get(getRoutes().getString("get_order_url"));
	}

	public static Response deleteOrder(int orderId) {
		return given()
				.pathParam("orderId", orderId)
			.when()
				.delete(getRoutes().getString("delete_order_url"));
	}
}
