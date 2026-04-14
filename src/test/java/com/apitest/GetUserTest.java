package com.apitest;
import io.restassured.RestAssured;
	import io.restassured.response.Response;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import static org.hamcrest.Matchers.equalTo;
	public class GetUserTest {
		

		@Test
		public void testGetUsers() {

		    RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

		    Response response = RestAssured
		        .given()
		        .when()
		        .get("/posts");

		    System.out.println("Status: " + response.getStatusCode());
		    System.out.println("Body: " + response.getBody().asString());

		    Assert.assertEquals(response.getStatusCode(), 200);
		    String firstTitle = response.jsonPath().getString("get(0).title");
		    System.out.println("First post title: " + firstTitle);
		    Assert.assertNotNull(firstTitle, "Title should not be null");
		    Assert.assertEquals(firstTitle, "sunt aut facere repellat provident occaecati excepturi optio reprehenderit");
		    RestAssured
		    .given()
		    .when()
		    .get("/posts")
		    .then()
		    .body("size()", equalTo(100));
		}
	}
	