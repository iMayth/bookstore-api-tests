package com.example.bookstore.clients;

import com.example.bookstore.core.ApiClient;
import com.example.bookstore.model.Book;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class BooksClient extends ApiClient {
    public Response getAll() { return given().spec(spec).get("/Books"); }
    public Response getById(int id) { return given().spec(spec).get("/Books/{id}", id); }
    public Response create(Book book) { return given().spec(spec).body(book).post("/Books"); }
    public Response update(int id, Book book) { return given().spec(spec).body(book).put("/Books/{id}", id); }
    public Response delete(int id) { return given().spec(spec).delete("/Books/{id}", id); }
}
