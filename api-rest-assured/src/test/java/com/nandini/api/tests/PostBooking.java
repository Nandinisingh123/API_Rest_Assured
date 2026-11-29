package com.nandini.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PostBooking {

    private static String requestBody = "{\n" +
            "    \"firstname\": \"Nandini\",\n" +
            "    \"lastname\": \"Singh\",\n" +
            "    \"totalprice\": 1000,\n" +
            "    \"depositpaid\": true,\n" +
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
    public void postBookingTest() {
        Response response = given()
                .header("Content-type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody)
            .when()
                .post()
            .then()
                .log().all()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("bookingid"));
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"), "Nandini");
        Assert.assertEquals(response.jsonPath().getString("booking.lastname"), "Singh");
        Assert.assertEquals(response.jsonPath().getInt("booking.totalprice"), 1000);
        //TestNG argument order: TestNG's Assert.assertEquals takes (actual, expected)
    }
}