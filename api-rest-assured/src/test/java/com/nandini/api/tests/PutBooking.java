package com.nandini.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PutBooking {

    private static String requestBody = "{\n" +
            "    \"firstname\": \"Nandini\",\n" +
            "    \"lastname\": \"Chauhan\",\n" +
            "    \"totalprice\": 1000,\n" +
            "    \"depositpaid\": false,\n" +
            "    \"bookingdates\": {\n" +
            "        \"checkin\": \"2026-01-01\",\n" +
            "        \"checkout\": \"2026-01-10\"\n" +
            "    },\n" +
            "    \"additionalneeds\": \"Dinner\"\n" +
            "}";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        RestAssured.basePath = "/booking";
    }

    @Test
    public void putBookingTest() {
        Response response = given()
                .auth().preemptive().basic("admin", "password123") //for put u need to add authentication
                .header("Content-type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody)
            .when()
                .put("/1435")
            .then()
                .log().all()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("firstname"), "Nandini");
        Assert.assertEquals(response.jsonPath().getString("lastname"), "Chauhan");
        //TestNG argument order: TestNG's Assert.assertEquals takes (actual, expected)
    }
}