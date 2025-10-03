package com.example.bookstore.hooks;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.io.ByteArrayInputStream;

public class TestHooks {

    public static Response lastResponse;

    @AfterStep
    public void afterEach(Scenario sc) {
        Allure.addAttachment("Scenario", sc.getName());

        if (lastResponse != null) {

            Allure.addAttachment("Status Code",
                    new ByteArrayInputStream(
                            String.valueOf(lastResponse.statusCode()).getBytes()
                    ));

            Allure.addAttachment("Response Body", "application/json",
                    lastResponse.asPrettyString(), "json");
        }
    }
}
