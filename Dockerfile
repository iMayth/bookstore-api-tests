
FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src

ARG BASE_URL=https://fakerestapi.azurewebsites.net
ENV BASE_URL=${BASE_URL}

RUN mvn clean test -DbaseUrl=${BASE_URL}
RUN mvn allure:report

