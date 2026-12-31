#Promp
You are working inside the local Maven project at:
D:\projects\API\RestAssuredHybridFramework

Before writing any code, inspect the existing framework files to match their exact package names, coding style, Lombok/POJO conventions, Log4j2 logger setup, Java Faker usage, TestNG annotations, and assertion patterns:
1. pom.xml
2. testng.xml
3. src/test/resources/routes.properties
4. src/test/resources/log4j2.xml
5. src/test/java/api/endpoints/Routes.java
6. src/test/java/api/endpoints/UserEndPoints.java
7. src/test/java/api/endpoints/UserEndPoints2.java
8. src/test/java/api/payloads/User.java
9. src/test/java/api/test/UserTests.java
10. src/test/java/api/test/UserTests2.java
11. src/test/java/api/utilities/ExtentReportManager.java

Task: Automate the Swagger Petstore v2 Store module (https://petstore.swagger.io/v2) following the exact architecture of the existing User module.

Store API Endpoints to Implement:
- GET    /store/inventory         -> Returns pet inventories map by status (200 OK)
- POST   /store/order             -> Place a new order for a pet (200 OK)
- GET    /store/order/{orderId}   -> Find purchase order by ID (200 OK; 404 when not found)
- DELETE /store/order/{orderId}   -> Delete purchase order by ID (200 OK; 404 when not found)

Order JSON Payload Schema:
{
"id": 101,
"petId": 1,
"quantity": 2,
"shipDate": "2026-12-31T15:30:00.000Z",
"status": "placed",
"complete": true
}

Required Changes & New Files:
1. Payload Model (`src/test/java/api/payloads/Order.java`):
   - Create an `Order` POJO matching `User.java` conventions with fields: `id` (long/int), `petId` (long/int), `quantity` (int), `shipDate` (String, ISO-8601 format), `status` (String), and `complete` (boolean).

2. Route Constants (`src/test/java/api/endpoints/Routes.java`):
   - Add Store endpoint constants alongside the existing User routes:
      - `get_inventory_url = base_url + "/store/inventory"`
      - `post_order_url = base_url + "/store/order"`
      - `get_order_url = base_url + "/store/order/{orderId}"`
      - `delete_order_url = base_url + "/store/order/{orderId}"`

3. Externalized Routes (`src/test/resources/routes.properties`):
   - Add `get_inventory_url`, `post_order_url`, `get_order_url`, and `delete_order_url` entries matching the existing property naming convention.

4. Endpoint Service Classes (`src/test/java/api/endpoints/`):
   - Create `StoreEndPoints.java` (mirroring `UserEndPoints.java`, reading URLs from `Routes.java`) with methods: `getInventory()`, `createOrder(Order payload)`, `getOrder(int orderId)`, and `deleteOrder(int orderId)`.
   - Create `StoreEndPoints2.java` (mirroring `UserEndPoints2.java`, reading URLs from `routes.properties` via `ResourceBundle`) with the same four methods.

5. TestNG Test Classes (`src/test/java/api/test/`):
   - Create `StoreTests.java` (mirroring `UserTests.java`, using `StoreEndPoints`, Java Faker for dynamic positive order IDs/quantities, Log4j2 logging, and sequential `@Test(priority = ...)` execution):
      - Priority 1: `testGetStoreInventory` -> Verify `200` status code and non-empty JSON response body.
      - Priority 2: `testPostOrder` -> Create an order, verify `200` status code, and assert returned `id`, `petId`, `quantity`, `status`, and `complete` match the request payload.
      - Priority 3: `testGetOrderById` -> Retrieve the created order by `orderId`, verify `200` status code, and validate response fields.
      - Priority 4: `testDeleteOrderById` -> Delete the created order by `orderId` and verify `200` status code.
      - Priority 5: `testGetDeletedOrderById` -> Send `GET /store/order/{orderId}` for the deleted order and verify `404` status code.
   - Create `StoreTests2.java` (mirroring `UserTests2.java`, using `StoreEndPoints2` backed by `routes.properties`).

6. Suite Configuration (`testng.xml`):
   - Register `api.test.StoreTests` in `testng.xml` without removing `ExtentReportManager` or existing `UserTests` entries.

Verification Rules:
- Do not modify existing `User*` classes or `pom.xml` dependencies unless required for compilation.
- After generating the files, run `mvn clean test -Dtest=api.test.StoreTests` and fix any compilation or assertion issues until the suite passes cleanly.