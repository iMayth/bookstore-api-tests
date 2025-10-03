@authors
Feature: Authors API CRUD operations

  Background:
    Given the API is reachable

  Scenario: Get all authors
    When I get all authors
    Then the author response status should be 200

  Scenario: Get author by existing id
    When I get the author by id 1
    Then the author response status should be 200
    And the author firstname should not be null

  Scenario: Get author by non-existing id
    When I get the author by id 999999
    Then the author response status should be 404

  Scenario: Create an author
    When I create an author with id 12345 idBook 1 firstName "John" lastName "Doe"
    Then the author response status should be 200

  Scenario: Create an author with missing firstName
    When I create an author with id 123123 idBook 1 firstName "" lastName "Surname"
    Then the author response status should be 400

  Scenario: Update existing author
    When I update the author with id 1 firstName to "New Name"
    Then the author response status should be 200

  Scenario: Update non-existing author
    When I update the author with id 9999 firstName to "No Name"
    Then the author response status should be 404

  Scenario: Delete existing author
    When I delete the author by id 1
    Then the author response status should be 200

  Scenario: Delete non-existing author
    When I delete the author by id 9999
    Then the author response status should be 404
