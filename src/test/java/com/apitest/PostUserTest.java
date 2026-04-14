package com.apitest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PostUserTest {

    @Test
    public void testCreatePost() {

        String requestBody = "{\n" +
                "  \"title\": \"My Test Post\",\n" +
                "  \"body\": \"This is a test body\",\n" +
                "  \"userId\": 1\n" +
                "}";

        Response response = RestAssured
                .given()
                    .baseUri("https://jsonplaceholder.typicode.com")
                    .header("Content-Type", "application/json")
                    .body(requestBody)
                .when()
                    .post("/posts")
                .then()
                    .extract().response();

        // Assert status code
        Assert.assertEquals(response.getStatusCode(), 201);

        // Assert response body fields using jsonPath
        String title = response.jsonPath().getString("title");
        String body = response.jsonPath().getString("body");
        int userId = response.jsonPath().getInt("userId");

        Assert.assertEquals(title, "My Test Post");
        Assert.assertEquals(body, "This is a test body");
        Assert.assertEquals(userId, 1);

        System.out.println("POST Response: " + response.asPrettyString());
    }
}