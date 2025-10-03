package com.example.bookstore.clients;

import com.example.bookstore.core.ApiClient;
import com.example.bookstore.model.Author;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthorsClient extends ApiClient {
    public Response getAll() { return given().spec(spec).get("/Authors"); }
    public Response getById(int id) { return given().spec(spec).get("/Authors/{id}", id); }
    public Response create(Author author) { return given().spec(spec).body(author).post("/Authors"); }
    public Response update(int id, Author author) { return given().spec(spec).body(author).put("/Authors/{id}", id); }
    public Response delete(int id) { return given().spec(spec).delete("/Authors/{id}", id); }
}
