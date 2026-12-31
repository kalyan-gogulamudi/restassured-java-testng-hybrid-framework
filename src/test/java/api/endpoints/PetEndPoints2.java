package api.endpoints;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ResourceBundle;

import api.payloads.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndPoints2 {

	private static ResourceBundle getRoutes() {
		return ResourceBundle.getBundle("routes");
	}

	public static Response createPet(Pet payload) {
		return given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.post(getRoutes().getString("post_pet_url"));
	}

	public static Response getPet(int petId) {
		return given()
				.pathParam("petId", petId)
			.when()
				.get(getRoutes().getString("get_pet_url"));
	}

	public static Response getPetsByStatus(String status) {
		return given()
				.queryParam("status", status)
			.when()
				.get(getRoutes().getString("get_pet_by_status_url"));
	}

	public static Response updatePet(Pet payload) {
		return given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.put(getRoutes().getString("put_pet_url"));
	}

	public static Response uploadPetImage(int petId, String additionalMetadata, File imageFile) {
		return given()
				.pathParam("petId", petId)
				.multiPart("additionalMetadata", additionalMetadata)
				.multiPart("file", imageFile)
			.when()
				.post(getRoutes().getString("upload_pet_image_url"));
	}

	public static Response deletePet(int petId) {
		return given()
				.pathParam("petId", petId)
			.when()
				.delete(getRoutes().getString("delete_pet_url"));
	}
}

