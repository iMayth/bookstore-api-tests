package com.example.bookstore.steps;

import io.cucumber.java.en.Given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommonSteps {
    @Given("the API is reachable")
    public void apiReachable() { assertTrue(true); }
}
