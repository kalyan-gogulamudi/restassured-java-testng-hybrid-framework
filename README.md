<div align="center">

# 🚀 RestAssured Java TestNG Hybrid Framework

**A modular, data-driven REST API test automation framework built with Java 17, REST Assured, and TestNG.**

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![REST Assured](https://img.shields.io/badge/REST%20Assured-5.1.1-009639?style=for-the-badge)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.6.1-FF4500?style=for-the-badge)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Apache%20Maven-POM-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![ExtentReports](https://img.shields.io/badge/Reporting-ExtentReports%205-2B579A?style=for-the-badge)](https://www.extentreports.com/)

[Repository](https://github.com/kalyan-gogulamudi/restassured-java-testng-hybrid-framework) • [Project Structure](#-project-structure) • [Setup & Execution](#-getting-started) • [Reporting](#-reporting--logging) • [Author](#-author)

</div>

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Architecture](#-architecture)
- [Key Features](#-key-features)
- [Technology Stack](#-technology-stack)
- [Application Under Test (AUT)](#-application-under-test-aut)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Running Tests](#-running-tests)
- [Continuous Integration (CI)](#-continuous-integration-ci)
- [Framework Design Highlights](#-framework-design-highlights)
- [Reporting & Logging](#-reporting--logging)
- [Extending the Framework](#-extending-the-framework)
- [AI-Assisted Generation](#-ai-assisted-generation)
- [Known Considerations](#-known-considerations)
- [Author](#-author)

---

## 📖 Overview

This repository implements an enterprise-style **Hybrid API Automation Framework** validating the **Swagger Petstore v2 User API**. It separates HTTP endpoint definitions, POJO payload models, test data providers, and reporting/logging utilities from test execution logic—supporting both randomized dynamic test runs (via Java Faker) and structured spreadsheet-driven runs (via Apache POI).

---

## 🏗 Architecture

```mermaid
flowchart LR
    A[testng.xml / Maven CLI] --> B[Test Layer\napi.test.*]
    C[Excel / Java Faker\napi.utilities.*] --> B
    B --> D[Payload Models\napi.payloads.User]
    B --> E[Endpoint Layer\napi.endpoints.*]
    F[Routes.java / routes.properties] --> E
    E --> G[(Swagger Petstore v2 API)]
    G --> B
    B --> H[ExtentReports HTML\n& Log4j2 Logs]
```

---

## ✨ Key Features

- **End-to-End User CRUD Coverage:** Automates `POST`, `GET`, `PUT`, and `DELETE` operations with status code and response payload assertions.
- **Dual Endpoint Management:** Demonstrates both compile-time route constants (`Routes.java`) and externalized environment configuration (`routes.properties` via `ResourceBundle`).
- **Hybrid Test Data Strategy:**
  - **Dynamic Data:** Generates randomized user payloads at runtime using **Java Faker**.
  - **Data-Driven Testing (DDT):** Reads multi-row user datasets from `.xlsx` workbooks using **Apache POI** and TestNG `@DataProvider`.
- **POJO Serialization:** Uses plain Java models (`api.payloads.User`) serialized cleanly into JSON request bodies.
- **Rich Observability:** Captures step-level execution logs via **Log4j2** and generates timestamped interactive HTML dashboards via **ExtentReports**.
- **Maven & TestNG Integration:** Supports full suite execution, class-level filtering, and single-method CLI execution.

---

## 🛠 Technology Stack

| Category | Tool / Library | Version | Purpose |
| :--- | :--- | :--- | :--- |
| **Language** | Java (JDK) | `17` | Core programming language |
| **Build Tool** | Apache Maven | POM-based | Dependency management and build lifecycle |
| **API Client** | REST Assured | `5.1.1` | HTTP request building and response validation |
| **Test Runner** | TestNG | `7.6.1` | Suite orchestration, priorities, listeners, and `@DataProvider` |
| **Data-Driven** | Apache POI | `5.2.2` | Reading and writing `.xlsx` Excel test data |
| **Test Data** | Java Faker | `1.0.2` | Dynamic, realistic synthetic user data generation |
| **Reporting** | ExtentReports | `5.0.9` | Timestamped HTML test execution reports |
| **Logging** | Log4j2 | `2.18.0` | Console and rolling file diagnostic logging |
| **Boilerplate** | Lombok | `1.18.30` | Compile-time annotations |
| **Auth Support** | ScribeJava | `8.3.1` | OAuth API authentication support |

---

## 🌐 Application Under Test (AUT)

The test suite targets the public **Swagger Petstore v2** REST API:

```text
Base URI: [https://petstore.swagger.io/v2](https://petstore.swagger.io/v2)
```

| Operation | HTTP Method | Endpoint | Description |
| :--- | :--- | :--- | :--- |
| **Create User** | `POST` | `/user` | Creates a new user record from a JSON payload |
| **Get User** | `GET` | `/user/{username}` | Retrieves user profile details by `username` |
| **Update User** | `PUT` | `/user/{username}` | Updates an existing user's profile fields |
| **Delete User** | `DELETE` | `/user/{username}` | Deletes a user record by `username` |

> **Note:** Active internet connectivity is required to communicate with the public Petstore service.

---

## 📂 Project Structure

```text
restassured-java-testng-hybrid-framework/
├── prompt.md                               # AI prompts used to generate the Store and Pet modules
├── pom.xml                                  # Maven dependencies, properties, and Surefire plugin
├── testng.xml                               # TestNG suite definition and ExtentReports listener
├── testData/
│   └── Userdata.xlsx                        # Excel workbook for data-driven test scenarios
├── src/
│   └── test/
│       ├── java/
│       │   └── api/
│       │       ├── endpoints/
│       │       │   ├── Routes.java          # Centralized base URL and endpoint constants
│       │       │   ├── UserEndPoints.java   # User CRUD service methods using Routes.java
│       │       │   ├── UserEndPoints2.java  # User CRUD service methods using routes.properties
│       │       │   ├── StoreEndPoints.java  # Store service methods using Routes.java
│       │       │   ├── StoreEndPoints2.java # Store service methods using routes.properties
│       │       │   ├── PetEndPoints.java    # Pet service methods using Routes.java
│       │       │   └── PetEndPoints2.java   # Pet service methods using routes.properties
│       │       ├── payloads/
│       │       │   ├── User.java            # POJO model for User serialization
│       │       │   ├── Order.java           # POJO model for Store order serialization
│       │       │   ├── Category.java        # POJO model for Pet category
│       │       │   ├── Tag.java             # POJO model for Pet tags
│       │       │   └── Pet.java             # POJO model for Pet serialization
│       │       ├── test/
│       │       │   ├── UserTests.java       # User CRUD flow using Routes.java + Java Faker
│       │       │   ├── UserTests2.java      # User CRUD flow using externalized routes.properties
│       │       │   ├── StoreTests.java      # Store inventory and order tests
│       │       │   ├── StoreTests2.java     # Store tests using externalized routes.properties
│       │       │   ├── PetTests.java        # Pet CRUD, status, and image upload tests
│       │       │   ├── PetTests2.java       # Pet tests using externalized routes.properties
│       │       │   └── DataDrivenTests.java # Excel-driven user creation and deletion tests
│       │       └── utilities/
│       │           ├── DataProviders.java   # TestNG @DataProvider methods (Data, UserNames)
│       │           ├── XLUtility.java       # Apache POI Excel reader/writer helper
│       │           └── ExtentReportManager.java # ITestListener implementation for ExtentReports
│       └── resources/
│           ├── routes.properties            # Externalized API endpoint URLs
│           └── log4j2.xml                   # Log4j2 appender and log level configuration
├── logs/                                    # Generated Log4j2 runtime logs (automation.log)
├── reports/                                 # Generated ExtentReports HTML reports
└── target/                                  # Compiled classes and Maven Surefire outputs
```

---

## 🚀 Getting Started

### Prerequisites

Ensure the following tools are installed and configured in your system `PATH`:

- **JDK 17** or later
- **Apache Maven 3.6** or later
- **Git**
- **IDE (Optional):** IntelliJ IDEA or Eclipse with the TestNG plugin

Verify your environment:

```powershell
java -version
mvn -version
```

### Installation

1. **Clone the repository:**
   ```powershell
   git clone [https://github.com/kalyan-gogulamudi/restassured-java-testng-hybrid-framework.git](https://github.com/kalyan-gogulamudi/restassured-java-testng-hybrid-framework.git)
   cd restassured-java-testng-hybrid-framework
   ```

2. **Download dependencies and compile the project:**
   ```powershell
   mvn clean compile
   ```

---

## ▶ Running Tests

### Maven CLI Commands

| Execution Scope | Command |
| :--- | :--- |
| **Run full test lifecycle** | `mvn clean test` |
| **Run via TestNG suite XML** | `mvn clean test -DsuiteXmlFile=testng.xml` |
| **Run a single test class** | `mvn clean test -Dtest=api.test.UserTests` |
| **Run a single test method** | `mvn clean test -Dtest=api.test.UserTests#testPostUser` |

### Enabling Optional Suite Classes in `testng.xml`

By default, `PetSuite` in `testng.xml` executes `api.test.UserTests`. Additional classes (`api.test.UserTests2` and `api.test.DataDrivenTests`, referenced in comments as `DDTests`) can be enabled by uncommenting or adding their `<class>` entries inside `testng.xml`:

```xml
<classes>
    <class name="api.test.UserTests"/>
    <class name="api.test.UserTests2"/>
    <class name="api.test.DataDrivenTests"/>
</classes>
```

---

## 🔄 Continuous Integration (CI)

The framework supports automated test execution with both Jenkins and GitHub Actions. Both CI jobs run the Maven/TestNG suite against the public Swagger Petstore API, so the build agent or hosted runner must have internet access.

### Running Tests in Jenkins

1. **Prepare Jenkins:** Ensure the Jenkins agent has JDK 17 and Apache Maven 3.6 or later available on `PATH`.
2. **Create a Pipeline job:** Connect the job to this Git repository and configure it to use the root-level `Jenkinsfile` (or create a Multibranch Pipeline to discover it automatically).
3. **Run the pipeline:** The Jenkinsfile checks out the repository and runs `mvn -B clean test`. Maven executes the TestNG suite configured in `testng.xml`.
4. **Review results:** The post-build step publishes `target/surefire-reports/TEST-*.xml` results and archives generated HTML reports under `reports/` and logs under `logs/`, even when tests fail. Empty results or archives are allowed.

### Running Tests in GitHub Actions

The `.github/workflows/maven.yml` workflow runs on every push, pull request, and manual dispatch (`workflow_dispatch`). It uses an Ubuntu hosted runner, checks out the repository, installs Temurin Java 17, and enables Maven dependency caching.

1. **Enable Actions:** Push the repository to GitHub and ensure Actions are permitted for the repository.
2. **Start a run:** Push a commit or open/update a pull request to trigger the workflow automatically. To run it manually, open the repository's **Actions** tab, select **Maven Tests**, and choose **Run workflow**.
3. **Review results:** The workflow runs `mvn --batch-mode --no-transfer-progress clean test`. On completion, download the `test-reports` artifact from the run's summary to inspect Surefire results, ExtentReports, and Log4j2 logs. Artifact upload runs even if tests fail.

---

## 🧩 Framework Design Highlights

### 1. Test Execution Flow (`UserTests` / `UserTests2`)

A shared `User` POJO is initialized with randomized data in `@BeforeClass`, and tests run sequentially via TestNG `priority`:

1. `testPostUser` — Creates a new user (`POST /user`)
2. `testGetUserByName` — Fetches the newly created user (`GET /user/{username}`)
3. `testUpdateUserByName` — Modifies `firstName`, `lastName`, and `email` (`PUT /user/{username}`) and verifies the update
4. `testDeleteUserByName` — Removes the user (`DELETE /user/{username}`)

### 2. Payload Model (`api.payloads.User`)

Encapsulates user attributes (`id`, `username`, `firstName`, `lastName`, `email`, `password`, `phone`, `userStatus`) and is automatically serialized into JSON by REST Assured during `POST` and `PUT` requests.

### 3. Endpoint Configuration Styles

- **Constant-Based (`UserEndPoints` + `Routes.java`):** Stores base URL and path templates as Java `public static final` constants.
- **Property-Based (`UserEndPoints2` + `routes.properties`):** Loads full endpoint URLs dynamically via `ResourceBundle`, simplifying environment switching without recompiling Java code:
  ```properties
  post_url=[https://petstore.swagger.io/v2/user](https://petstore.swagger.io/v2/user)
  get_url=[https://petstore.swagger.io/v2/user/](https://petstore.swagger.io/v2/user/){username}
  update_url=[https://petstore.swagger.io/v2/user/](https://petstore.swagger.io/v2/user/){username}
  delete_url=[https://petstore.swagger.io/v2/user/](https://petstore.swagger.io/v2/user/){username}
  ```

### 4. Excel Data-Driven Testing (`DataDrivenTests`)

`DataProviders` uses `XLUtility` to parse `testData/Userdata.xlsx` (`Sheet1`), skipping row `0` (headers):

| Column Index | Field Name | Used By `@DataProvider` |
| :---: | :--- | :--- |
| `1` | User ID | `Data` (`testPostuser`) |
| `2` | Username | `Data` & `UserNames` (`testDeleteUserByName`) |
| `3` | First Name | `Data` |
| `4` | Last Name | `Data` |
| `5` | Email | `Data` |
| `6` | Password | `Data` |
| `7` | Phone | `Data` |

---

## 📊 Reporting & Logging

| Artifact | Location | Details |
| :--- | :--- | :--- |
| **ExtentReports HTML** | `reports/Test-Report-<timestamp>.html` | Generated automatically via `ExtentReportManager` listener; includes pass/fail/skip metrics and test details |
| **Maven Surefire Reports** | `target/surefire-reports/` | Standard XML and HTML execution summaries generated by Maven |
| **Log4j2 Execution Logs** | `logs/automation.log` | Configured via `src/test/resources/log4j2.xml` to capture debug-level request/test trace logs |

### Execution Screenshots

#### Jenkins CI Pipeline — Build #2

![Jenkins CI Pipeline — Build #2](img.png)

#### Extent Reports Dashboard

![Extent Reports Dashboard](img_1.png)

---

## 🔧 Extending the Framework

To onboard a new API module (for example, **Pet** or **Store** endpoints):

1. **Model the payload:** Create a new POJO class under `src/test/java/api/payloads/`.
2. **Define routes:** Add endpoint constants to `Routes.java` and URL entries to `src/test/resources/routes.properties`.
3. **Create service methods:** Implement reusable REST Assured CRUD methods under `src/test/java/api/endpoints/`.
4. **Add test data (optional):** Add a worksheet or workbook under `testData/` and a corresponding `@DataProvider` in `DataProviders.java`.
5. **Write tests:** Create a TestNG class under `src/test/java/api/test/` using `@BeforeClass` and `@Test(priority = ...)`.
6. **Register & run:** Add the class to `testng.xml` and execute `mvn clean test`.

---

## 🤖 AI-Assisted Generation

The Store and Pet automation modules were created using AI-assisted code generation prompts in [`prompt.md`](prompt.md).

- The **Store prompt** specifies the order payload model, Store routes, endpoint service classes, and sequential inventory/order TestNG tests.
- The **Pet prompt** specifies Pet, Category, and Tag payload models, Pet routes, endpoint service methods, and tests for CRUD, status filtering, and image upload.
- Generated modules follow the existing framework conventions: REST Assured request methods, TestNG priorities and lifecycle hooks, Java Faker data generation, Log4j2 logging, and ExtentReports integration.
- `testng.xml` registers `api.test.StoreTests` and `api.test.PetTests` for suite execution.

Run the generated module tests independently:

`mvn clean test -Dtest=api.test.StoreTests`

`mvn clean test -Dtest=api.test.PetTests`

> AI-generated code should be reviewed and verified against the live API before being considered production-ready.

---

## ⚠️ Known Considerations

- **Shared Public Environment:** Swagger Petstore is a public sandbox shared globally, so created users, orders, and pets may be modified or purged externally.
- **Stateful CRUD Tests:** Store and Pet test methods run in priority order because later methods depend on records created by earlier methods.
- **Dynamic Data:** Java Faker generates positive dynamic IDs and values for data variation across test runs.
- **Generated Artifacts:** `logs/`, `reports/`, and `target/` are runtime build outputs and should remain excluded from version control.

---

## 👨‍💻 Author

**G Kalyan Kumar**  
*QA Tech Lead & Test Automation Engineer*

- **GitHub:** [@kalyan-gogulamudi](https://github.com/kalyan-gogulamudi)
- **Repository:** [restassured-java-testng-hybrid-framework](https://github.com/kalyan-gogulamudi/restassured-java-testng-hybrid-framework)