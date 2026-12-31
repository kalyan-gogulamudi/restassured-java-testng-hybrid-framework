package api.test;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndPoints;
import api.payloads.Category;
import api.payloads.Pet;
import api.payloads.Tag;
import io.restassured.response.Response;

public class PetTests {

	Faker faker;
	Pet petPayload;
	File imageFile;
	public Logger logger;

	@BeforeClass
	public void setup() throws Exception {
		faker = new Faker();
		petPayload = new Pet();

		petPayload.setId(faker.number().numberBetween(10000, 999999));
		petPayload.setName(faker.name().firstName());

		Category category = new Category();
		category.setId(faker.number().numberBetween(1, 100));
		category.setName(faker.animal().name());
		petPayload.setCategory(category);

		petPayload.setPhotoUrls(Arrays.asList("https://example.com/" + faker.internet().uuid() + ".jpg"));

		Tag tag = new Tag();
		tag.setId(faker.number().numberBetween(1, 100));
		tag.setName(faker.color().name());
		petPayload.setTags(Arrays.asList(tag));
		petPayload.setStatus("available");

		Path tempFile = Files.createTempFile("pet-upload-", ".txt");
		Files.write(tempFile, "Pet image test upload".getBytes(StandardCharsets.UTF_8));
		imageFile = tempFile.toFile();
		imageFile.deleteOnExit();

		logger = LogManager.getLogger(this.getClass());
		logger.debug("Pet test setup completed");
	}

	@Test(priority = 1)
	public void testPostPet() {
		logger.info("********** Creating pet ***************");
		Response response = PetEndPoints.createPet(petPayload);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("id"), petPayload.getId());
		Assert.assertEquals(response.jsonPath().getString("name"), petPayload.getName());
		Assert.assertEquals(response.jsonPath().getString("category.name"), petPayload.getCategory().getName());
		Assert.assertEquals(response.jsonPath().getString("status"), petPayload.getStatus());
		logger.info("********** Pet is created ***************");
	}

	@Test(priority = 2)
	public void testGetPetById() {
		logger.info("********** Reading pet info ***************");
		Response response = PetEndPoints.getPet(petPayload.getId());
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("id"), petPayload.getId());
		Assert.assertEquals(response.jsonPath().getString("name"), petPayload.getName());
		Assert.assertEquals(response.jsonPath().getString("category.name"), petPayload.getCategory().getName());
		Assert.assertEquals(response.jsonPath().getString("status"), petPayload.getStatus());
	}

	@Test(priority = 3)
	public void testGetPetsByStatus() {
		logger.info("********** Finding pets by status ***************");
		Response response = PetEndPoints.getPetsByStatus("available");
		response.then().log().body();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getList("$").size() > 0);
	}

	@Test(priority = 4)
	public void testUpdatePet() {
		logger.info("********** Updating pet ***************");
		petPayload.setName(faker.name().firstName());
		petPayload.setStatus("sold");

		Response response = PetEndPoints.updatePet(petPayload);
		response.then().log().body();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getString("name"), petPayload.getName());
		Assert.assertEquals(response.jsonPath().getString("status"), petPayload.getStatus());
	}

	@Test(priority = 5)
	public void testUploadPetImage() {
		logger.info("********** Uploading pet image ***************");
		Response response = PetEndPoints.uploadPetImage(petPayload.getId(), "pet test image", imageFile);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 6)
	public void testDeletePetById() {
		logger.info("********** Deleting pet ***************");
		Response response = PetEndPoints.deletePet(petPayload.getId());
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 7)
	public void testGetDeletedPetById() {
		logger.info("********** Verifying deleted pet ***************");
		Response response = PetEndPoints.getPet(petPayload.getId());
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 404);
	}
}

