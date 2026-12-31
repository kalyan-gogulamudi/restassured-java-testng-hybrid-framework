package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payloads.Order;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints {

	public static Response getInventory() {
		return given()
				.accept(ContentType.JSON)
			.when()
				.get(Routes.get_inventory_url);
	}

	public static Response createOrder(Order payload) {
		return given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.post(Routes.post_order_url);
	}

	public static Response getOrder(int orderId) {
		return given()
				.pathParam("orderId", orderId)
			.when()
				.get(Routes.get_order_url);
	}

	public static Response deleteOrder(int orderId) {
		return given()
				.pathParam("orderId", orderId)
			.when()
				.delete(Routes.delete_order_url);
	}
}
