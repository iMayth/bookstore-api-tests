📚 Bookstore API Automation Tests
📌 Overview

This project is an API automation testing framework for the FakeRestAPI Bookstore service:
👉 https://fakerestapi.azurewebsites.net

It validates both happy paths and edge cases for the Books API and the optional Authors API.
The framework follows BDD style with Cucumber and generates Allure Reports for rich reporting.

Technologies

Java 17

Maven

RestAssured (API testing)

Cucumber (BDD)

JUnit 4 (test runner)

Allure Reports (test reporting)

Docker (containerized execution)

GitHub Actions (CI/CD integration)

🗂️ Project Structure

![img.png](img.png)


⚙️ Setup
Prerequisites

JDK 17+

Maven 3.9+

(Optional) Allure CLI for serving reports locally

Docker (if you want to run tests in a container)

Clone the project:

git clone https://github.com/<your-username>/bookstore-api-tests.git
cd bookstore-api-tests

▶️ Running Tests Locally

Run tests with default configuration:

mvn clean test


Run with custom baseUrl:

mvn clean test -DbaseUrl=https://fakerestapi.azurewebsites.net


Generate Allure report:

mvn allure:report


Report location:

target/site/allure-maven-plugin/index.html

🐳 Running Tests in Docker

Build Docker image:

docker build -t bookstore-tests .


Run tests inside container:

docker run --rm -e BASE_URL=https://fakerestapi.azurewebsites.net \
-v ${PWD}/target:/app/target bookstore-tests


Report will be generated at:

target/site/allure-maven-plugin/index.html

📊 Reporting

Allure Report is integrated via the allure-maven plugin.

Each test includes:

Request URI and body

Response status code and body

Pass/Fail status of each step

Report examples:

Local: target/site/allure-maven-plugin/index.html

GitHub Actions: uploaded as workflow artifact (allure-report)

⚡ CI/CD Integration

This project includes a GitHub Actions workflow (.github/workflows/tests.yml):

Checkout & Build

Run tests with Maven

Generate Allure report

Upload HTML report as artifact

Build Docker image

Run tests inside Docker

Artifacts:

allure-report → HTML report

allure-results → raw test results

🏃 Test Runner & Features

Runner: CucumberTestRunner executes all features under src/test/resources/features.

Features:

Books.feature → Covers create, get, update, delete, invalid cases.

Authors.feature → Covers the same CRUD operations for authors.

Steps: Implemented in BooksSteps and AuthorsSteps, reusing API clients for maintainability.

Run with tags:

mvn test -Dcucumber.filter.tags=@books
mvn test -Dcucumber.filter.tags=@authors


