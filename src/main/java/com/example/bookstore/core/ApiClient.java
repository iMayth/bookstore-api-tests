package com.example.bookstore.core;

import com.example.bookstore.config.Env;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    protected final RequestSpecification spec = new RequestSpecBuilder()
            .setBaseUri(Env.baseUrl())
            .setBasePath("/api/v1")
            .setContentType(ContentType.JSON)
            .log(LogDetail.URI)
            .log(LogDetail.BODY)
            .build();
}
