package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints2 {

	private static ResourceBundle getRoutes() {
		return ResourceBundle.getBundle("routes");
	}

	public static Response createUser(User payload) {
		return given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.post(getRoutes().getString("post_url"));
	}

	public static Response readUser(String userName) {
		return given()
				.pathParam("username", userName)
			.when()
				.get(getRoutes().getString("get_url"));
	}

	public static Response updateUser(String userName, User payload) {
		return given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				.body(payload)
			.when()
				.put(getRoutes().getString("update_url"));
	}

	public static Response deleteUser(String userName) {
		return given()
				.pathParam("username", userName)
			.when()
				.delete(getRoutes().getString("delete_url"));
	}
}
