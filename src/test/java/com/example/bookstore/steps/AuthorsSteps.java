package com.example.bookstore.steps;

import com.example.bookstore.clients.AuthorsClient;
import com.example.bookstore.hooks.TestHooks;
import com.example.bookstore.model.Author;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class AuthorsSteps {

    private final AuthorsClient authors = new AuthorsClient();


    @Then("the author response status should be {int}")
    public void authorStatusShouldBe(int code) {
        assertEquals(code, TestHooks.lastResponse.statusCode(), TestHooks.lastResponse.asString());
    }

    @And("the author firstname should not be null")
    public void authorFirstnameNotNull() {
        assertNotNull(TestHooks.lastResponse.jsonPath().getString("firstName[0]"));
    }

    @When("I get all authors")
    public void getAllAuthors() {
        TestHooks.lastResponse = authors.getAll();
    }

    @When("I get the author by id {int}")
    public void getAuthorById(int id) {
        TestHooks.lastResponse = authors.getById(id);
    }


    @When("I create an author with id {int} idBook {int} firstName {string} lastName {string}")
    public void createAuthor(int id, int idBook, String first, String last) {
        Author a = new Author();
        a.id = id;
        a.idBook = idBook;
        a.firstName = first;
        a.lastName = last;
        TestHooks.lastResponse = authors.create(a);
    }

    @When("I update the author with id {int} firstName to {string}")
    public void updateAuthorFirstname(int id, String newFirst) {
        Author upd = new Author();
        upd.id = id;
        upd.idBook = 1;
        upd.firstName = newFirst;
        upd.lastName = "updated";
        TestHooks.lastResponse = authors.update(id, upd);
    }

    @When("I delete the author by id {int}")
    public void deleteAuthor(int id) {
        TestHooks.lastResponse = authors.delete(id);
    }
}
