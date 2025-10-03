package com.example.bookstore.steps;

import com.example.bookstore.clients.BooksClient;

import com.example.bookstore.hooks.TestHooks;
import com.example.bookstore.model.Book;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class BooksSteps {

    private final BooksClient books = new BooksClient();
    private Integer storedId;

    @When("I create a book with id {int} title {string} and pageCount {int}")
    public void createBook(int id, String title, int pageCount) {
        Book b = new Book();
        b.id = id;
        b.title = title;
        b.description = "generated";
        b.pageCount = pageCount;
        b.excerpt = "sample";
        b.publishDate = "2025-10-03T09:30:17.174Z";
        TestHooks.lastResponse = books.create(b);
    }

    @Then("the response status should be {int} or {int}")
    public void statusEither(int s1, int s2) {
        int code = TestHooks.lastResponse.statusCode();
        assertTrue(code == s1 || code == s2, "was " + code + " body: " + TestHooks.lastResponse.asString());
    }

    @And("I store the created book id")
    public void storeId() { storedId = TestHooks.lastResponse.jsonPath().getInt("id"); assertNotNull(storedId); }

    @When("I get the book by the stored id")
    public void getStored() { TestHooks.lastResponse = books.getById(storedId); }

    @Then("the response status should be {int}")
    public void status(int s) { assertEquals(s, TestHooks.lastResponse.statusCode(), TestHooks.lastResponse.asString()); }

    @And("the book title should be {string}")
    public void assertTitle(String expected) { assertEquals(expected, TestHooks.lastResponse.jsonPath().getString("title")); }

    @When("I update the book title to {string}")
    public void updateTitle(String newTitle) {
        Book updated = TestHooks.lastResponse.as(Book.class);
        updated.title = newTitle;
        TestHooks.lastResponse = books.update(storedId, updated);
    }

    @When("I delete the book by the stored id")
    public void deleteStored() { TestHooks.lastResponse = books.delete(storedId); }

    @When("I get the book by id {int}")
    public void getById(int id) { TestHooks.lastResponse = books.getById(id); }

    @When("I create a book with missing title")
    public void createMissingTitle() {
        Book b = new Book(); b.pageCount = 10; b.description = "no title";
        TestHooks.lastResponse = books.create(b);
    }

    @When("I get all books")
    public void getAllBooks() {
        TestHooks.lastResponse = books.getAll();
    }

    @And("the book title should not be null")
    public void titleNotNull() {
        assertNotNull(TestHooks.lastResponse.jsonPath().getString("title[0]"));
    }

    @When("I update the book with id {int} title {string}")
    public void updateBook(int id, String newTitle) {
        Book updated = new Book();
        updated.id = id;
        updated.title = newTitle;
        updated.description = "updated";
        updated.pageCount = 200;
        updated.excerpt = "updated";
        updated.publishDate = "2021-01-01T00:00:00Z";
        TestHooks.lastResponse = books.update(id, updated);
    }

    @When("I delete the book by id {int}")
    public void deleteBook(int id) {
        TestHooks.lastResponse = books.delete(id);
    }


}
