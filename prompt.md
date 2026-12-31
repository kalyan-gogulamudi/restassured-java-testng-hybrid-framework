# Swagger Petstore v2 — AI Test Generation Prompts

Use these prompts in your IntelliJ AI assistant (Junie, Continue, CodeGPT, etc.) while `D:\projects\API\RestAssuredHybridFramework` is open to generate the **Store** and **Pet** automation modules matching your existing `User` module architecture.

---

## 1. Store Module Generation Prompt

```text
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
- Generate positive integer IDs via `faker.number().numberBetween(1000, 99999)` (avoid `hashCode()`, which can produce negative numbers).
- Do not modify existing `User*` classes or `pom.xml` dependencies unless required for compilation.
- After generating the files, run `mvn clean test -Dtest=api.test.StoreTests` and fix any compilation or assertion issues until the suite passes cleanly.
```

---

## 2. Pet Module Generation Prompt

```text
You are working inside the local Maven project at:
D:\projects\API\RestAssuredHybridFramework

Before writing any code, inspect the existing framework files to match their exact package names, coding style, POJO conventions, Log4j2 logger setup, Java Faker usage, TestNG annotations, and assertion patterns:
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

Task: Automate the Swagger Petstore v2 Pet module (https://petstore.swagger.io/v2) following the exact architecture of the existing User module.

Pet API Endpoints to Implement:
- POST   /pet                       -> Add a new pet to the store (200 OK)
- GET    /pet/{petId}               -> Find pet by ID (200 OK; 404 when not found)
- GET    /pet/findByStatus          -> Find pets by status query param e.g. ?status=available (200 OK)
- PUT    /pet                       -> Update an existing pet (200 OK)
- POST   /pet/{petId}/uploadImage   -> Upload an image using multipart/form-data (200 OK)
- DELETE /pet/{petId}               -> Delete a pet by ID (200 OK; 404 when not found)

Pet JSON Payload Schema:
{
  "id": 1001,
  "category": {
    "id": 1,
    "name": "Dogs"
  },
  "name": "Buddy",
  "photoUrls": [
    "https://example.com/buddy.jpg"
  ],
  "tags": [
    {
      "id": 1,
      "name": "friendly"
    }
  ],
  "status": "available"
}

Required Changes & New Files:
1. Payload Models (`src/test/java/api/payloads/`):
   - Create `Category.java` (`id`, `name`) and `Tag.java` (`id`, `name`) matching `User.java` style (getters/setters or Lombok annotations consistent with `User.java`).
   - Create `Pet.java` with fields: `id` (long/int), `category` (`Category`), `name` (String), `photoUrls` (`List<String>`), `tags` (`List<Tag>`), and `status` (String).

2. Route Constants (`src/test/java/api/endpoints/Routes.java`):
   - Add Pet endpoint constants alongside existing routes:
     - `post_pet_url = base_url + "/pet"`
     - `put_pet_url = base_url + "/pet"`
     - `get_pet_url = base_url + "/pet/{petId}"`
     - `get_pet_by_status_url = base_url + "/pet/findByStatus"`
     - `upload_pet_image_url = base_url + "/pet/{petId}/uploadImage"`
     - `delete_pet_url = base_url + "/pet/{petId}"`

3. Externalized Routes (`src/test/resources/routes.properties`):
   - Add `post_pet_url`, `put_pet_url`, `get_pet_url`, `get_pet_by_status_url`, `upload_pet_image_url`, and `delete_pet_url` entries matching the existing property naming convention.

4. Endpoint Service Classes (`src/test/java/api/endpoints/`):
   - Create `PetEndPoints.java` (mirroring `UserEndPoints.java`, reading URLs from `Routes.java`) with methods:
     - `createPet(Pet payload)`
     - `getPet(int petId)`
     - `getPetsByStatus(String status)` (using `.queryParam("status", status)`)
     - `updatePet(Pet payload)`
     - `uploadPetImage(int petId, String additionalMetadata, File imageFile)` (using `.multiPart("additionalMetadata", additionalMetadata)` and `.multiPart("file", imageFile)`)
     - `deletePet(int petId)`
   - Create `PetEndPoints2.java` (mirroring `UserEndPoints2.java`, reading URLs from `routes.properties` via `ResourceBundle`) with the same six methods.

5. TestNG Test Classes (`src/test/java/api/test/`):
   - Create `PetTests.java` (mirroring `UserTests.java`, using `PetEndPoints`, Java Faker for positive `petId`, pet name, category, tags, Log4j2 logging, and sequential `@Test(priority = ...)` execution):
     - Priority 1: `testPostPet` -> Create a pet, verify `200` status code, and assert returned `id`, `name`, `category.name`, and `status` match the payload.
     - Priority 2: `testGetPetById` -> Retrieve the created pet by `petId`, verify `200` status code, and assert response fields.
     - Priority 3: `testGetPetsByStatus` -> Query `status=available`, verify `200` status code, and assert a non-empty JSON array response.
     - Priority 4: `testUpdatePet` -> Update the pet's `name` and `status` (e.g., to `"sold"`), verify `200` status code, and assert updated values in the response.
     - Priority 5: `testUploadPetImage` -> Upload a small sample file (create a temporary test file in `@BeforeClass` if none exists in `testData/`) to `/pet/{petId}/uploadImage` and verify `200` status code.
     - Priority 6: `testDeletePetById` -> Delete the created pet by `petId` and verify `200` status code.
     - Priority 7: `testGetDeletedPetById` -> Call `GET /pet/{petId}` for the deleted pet and verify `404` status code.
   - Create `PetTests2.java` (mirroring `UserTests2.java`, using `PetEndPoints2` backed by `routes.properties`).

6. Suite Configuration (`testng.xml`):
   - Register `api.test.PetTests` in `testng.xml` without removing `ExtentReportManager` or existing `UserTests` / `StoreTests` entries.

Verification Rules:
- Generate positive integer IDs via `faker.number().numberBetween(10000, 999999)` (avoid `hashCode()`, which can produce negative numbers).
- Do not modify existing `User*` or `Store*` classes or `pom.xml` dependencies unless needed for compilation.
- After generating the files, run `mvn clean test -Dtest=api.test.PetTests` and resolve any compilation or assertion errors until all tests pass.
```