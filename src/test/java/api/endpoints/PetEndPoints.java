package api.endpoints;

import static io.restassured.RestAssured.given;

import java.io.File;

import api.payloads.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndPoints {

	public static Response createPet(Pet payload) {
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.post(Routes.post_pet_url);

		return response;
	}

	public static Response getPet(int petId) {
		Response response = given()
				.pathParam("petId", petId)
			.when()
				.get(Routes.get_pet_url);

		return response;
	}

	public static Response getPetsByStatus(String status) {
		Response response = given()
				.queryParam("status", status)
			.when()
				.get(Routes.get_pet_by_status_url);

		return response;
	}

	public static Response updatePet(Pet payload) {
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
				.put(Routes.put_pet_url);

		return response;
	}

	public static Response uploadPetImage(int petId, String additionalMetadata, File imageFile) {
		Response response = given()
				.pathParam("petId", petId)
				.multiPart("additionalMetadata", additionalMetadata)
				.multiPart("file", imageFile)
			.when()
				.post(Routes.upload_pet_image_url);

		return response;
	}

	public static Response deletePet(int petId) {
		Response response = given()
				.pathParam("petId", petId)
			.when()
				.delete(Routes.delete_pet_url);

		return response;
	}
}

