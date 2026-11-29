package com.nandini.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PatchBooking {

    private static String requestBody = "{\n" +
            "    \"firstname\": \"Nandu\",\n" +
            "    \"lastname\": \"Chauhan\"\n" +
            "}";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        RestAssured.basePath = "/booking";
    }

    @Test
    public void patchBookingTest() {
        Response response = given()
                .auth().preemptive().basic("admin", "password123") //for put u need to add authentication
                .header("Content-type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody)
            .when()
                .patch("/5")
            .then()
                .log().all()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("firstname"), "Nandu");
        Assert.assertEquals(response.jsonPath().getString("lastname"), "Chauhan");
        //TestNG argument order: TestNG's Assert.assertEquals takes (actual, expected)
    }
}