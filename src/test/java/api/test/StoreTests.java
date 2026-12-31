package api.test;

import java.time.Instant;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints;
import api.payloads.Order;
import io.restassured.response.Response;

public class StoreTests {

	Faker faker;
	Order orderPayload;
	int orderId;

	public Logger logger; // for logs

	@BeforeClass
	public void setup() {
		faker = new Faker();
		orderPayload = new Order();
		orderId = faker.number().numberBetween(1, 11);

		orderPayload.setId(orderId);
		orderPayload.setPetId(faker.number().numberBetween(1, 100));
		orderPayload.setQuantity(faker.number().numberBetween(1, 11));
		orderPayload.setShipDate(Instant.parse("2026-12-31T15:30:00.000Z").toString());
		orderPayload.setStatus("placed");
		orderPayload.setComplete(true);

		logger = LogManager.getLogger(this.getClass());
		logger.debug("debugging.....");
	}

	@Test(priority = 1)
	public void testGetStoreInventory() {
		logger.info("********** Reading store inventory ***************");
		Response response = StoreEndPoints.getInventory();
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertFalse(response.asString().isBlank(), "Inventory response should not be empty");
	}

	@Test(priority = 2)
	public void testPostOrder() {
		logger.info("********** Creating order ***************");
		Response response = StoreEndPoints.createOrder(orderPayload);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getLong("id"), orderPayload.getId());
		Assert.assertEquals(response.jsonPath().getLong("petId"), orderPayload.getPetId());
		Assert.assertEquals(response.jsonPath().getInt("quantity"), orderPayload.getQuantity());
		Assert.assertEquals(response.jsonPath().getString("status"), orderPayload.getStatus());
		Assert.assertEquals(response.jsonPath().getBoolean("complete"), orderPayload.isComplete());
		logger.info("********** Order created ***************");
	}

	@Test(priority = 3)
	public void testGetOrderById() {
		logger.info("********** Reading order ***************");
		Response response = StoreEndPoints.getOrder(orderId);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getLong("id"), orderPayload.getId());
		Assert.assertEquals(response.jsonPath().getLong("petId"), orderPayload.getPetId());
		Assert.assertEquals(response.jsonPath().getInt("quantity"), orderPayload.getQuantity());
		Assert.assertEquals(response.jsonPath().getString("status"), orderPayload.getStatus());
		Assert.assertEquals(response.jsonPath().getBoolean("complete"), orderPayload.isComplete());
	}

	@Test(priority = 4)
	public void testDeleteOrderById() {
		logger.info("********** Deleting order ***************");
		Response response = StoreEndPoints.deleteOrder(orderId);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("********** Order deleted ***************");
	}

	@Test(priority = 5)
	public void testGetDeletedOrderById() {
		logger.info("********** Verifying deleted order ***************");
		Response response = StoreEndPoints.getOrder(orderId);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 404);
	}
}
