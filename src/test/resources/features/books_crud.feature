@books
Feature: Books API CRUD operations

  Background:
    Given the API is reachable

  Scenario: Get all books
    When I get all books
    Then the response status should be 200

  Scenario: Get book by existing id
    When I get the book by id 1
    Then the response status should be 200
    And the book title should not be null

  Scenario: Get book by non-existing id
    When I get the book by id 999999
    Then the response status should be 404

  Scenario: Create a book
    When I create a book with id 1234 title "Book Title" and pageCount 222
    Then the response status should be 200

  Scenario: Create a book with missing title
    When I create a book with missing title
    Then the response status should be 400 or 422

  Scenario: Update existing book
    When I update the book with id 1 title "Updated Book Title"
    Then the response status should be 200

  Scenario: Update non-existing book
    When I update the book with id 999999 title "No Book"
    Then the response status should be 404

  Scenario: Delete existing book
    When I delete the book by id 1
    Then the response status should be 200

  Scenario: Delete non-existing book
    When I delete the book by id 999999
    Then the response status should be 404
