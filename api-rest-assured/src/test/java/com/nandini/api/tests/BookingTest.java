package com.nandini.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BookingTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        RestAssured.basePath = "/booking";
    }

    @Test
    public void getBookingTest() {
        Response response = given()
                .pathParam("id", 5)
                .accept("application/json")
            .when()
                .get("/{id}")
            .then()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getString("firstname"));
        Assert.assertNotNull(response.jsonPath().getString("lastname"));
    }
}