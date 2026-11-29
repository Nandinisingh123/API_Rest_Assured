package com.nandini.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteBooking {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        RestAssured.basePath = "/booking";
    }

    @Test
    public void deleteBookingTest() {
        Response response = given()
                .pathParam("id", 5)
                .auth().preemptive().basic("admin", "password123")
            .when()
                .delete("/{id}")
            .then()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
    }
}